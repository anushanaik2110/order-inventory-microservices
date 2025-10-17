package com.example.inventoryservice.factory;

import com.example.inventoryservice.dto.UpdateInventoryRequest;
import com.example.inventoryservice.model.Batch;
import com.example.inventoryservice.model.Product;
import com.example.inventoryservice.repository.BatchRepository;
import com.example.inventoryservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DefaultInventoryStrategy implements InventoryStrategy {

    private final ProductRepository productRepository;
    private final BatchRepository batchRepository;

    public DefaultInventoryStrategy(ProductRepository productRepository, BatchRepository batchRepository) {
        this.productRepository = productRepository;
        this.batchRepository = batchRepository;
    }

    @Override
    @Transactional
    public void updateInventory(UpdateInventoryRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + request.getProductId()));

        List<Batch> batches = batchRepository.findByProductOrderByExpiryDateAsc(product);

        for (UpdateInventoryRequest.OrderLine line : request.getLines()) {
            int remaining = line.getQuantity();

            if (line.getBatchCode() != null) {
                Optional<Batch> batchOpt = batches.stream().filter(b -> line.getBatchCode().equals(b.getBatchCode())).findFirst();
                if (!batchOpt.isPresent()) throw new IllegalArgumentException("Batch not found: " + line.getBatchCode());
                Batch b = batchOpt.get();
                if (b.getQuantity() < remaining) throw new IllegalArgumentException("Insufficient quantity in batch");
                b.setQuantity(b.getQuantity() - remaining);
                batchRepository.save(b);
                continue;
            }

            // FIFO by expiry (earliest expiry consumed first)
            for (Batch batch : batches) {
                if (remaining <= 0) break;
                if (batch.getQuantity() <= 0) continue;
                int take = Math.min(batch.getQuantity(), remaining);
                batch.setQuantity(batch.getQuantity() - take);
                remaining -= take;
                batchRepository.save(batch);
            }

            if (remaining > 0) throw new IllegalArgumentException("Insufficient inventory for product: " + product.getId());
        }
    }
}
