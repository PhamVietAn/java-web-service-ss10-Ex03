package rikkei.edu.ex03.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import rikkei.edu.ex03.model.dto.InventoryDTO;
import rikkei.edu.ex03.model.dto.ProductDTO;
import rikkei.edu.ex03.model.dto.WarehouseKeeperDTO;
import rikkei.edu.ex03.model.entity.Product;
import rikkei.edu.ex03.model.entity.WarehouseKeeper;
import rikkei.edu.ex03.repository.ProductRepository;
import rikkei.edu.ex03.repository.WarehouseKeeperRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    public Product createProduct(ProductDTO productDTO) {

        log.info(
                "Bắt đầu tạo sản phẩm: name={}, sku={}, quantity={}",
                productDTO.getName(),
                productDTO.getSku(),
                productDTO.getQuantity()
        );

        Product product = Product.builder()
                .name(productDTO.getName())
                .sku(productDTO.getSku())
                .quantity(productDTO.getQuantity())
                .build();

        Product savedProduct = productRepository.save(product);

        log.info(
                "Tạo sản phẩm thành công: productId={}, name={}, sku={}, quantity={}",
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getSku(),
                savedProduct.getQuantity()
        );

        return savedProduct;
    }

    public WarehouseKeeper createKeeper(WarehouseKeeperDTO warehouseKeeperDTO) {

        log.info(
                "Bắt đầu tạo nhân viên kho: fullName={}, staffCode={}",
                warehouseKeeperDTO.getFullName(),
                warehouseKeeperDTO.getStaffCode()
        );

        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(warehouseKeeperDTO.getFullName())
                .staffCode(warehouseKeeperDTO.getStaffCode())
                .build();

        WarehouseKeeper savedKeeper = warehouseKeeperRepository.save(keeper);

        log.info(
                "Tạo nhân viên kho thành công: keeperId={}, fullName={}, staffCode={}",
                savedKeeper.getId(),
                savedKeeper.getFullName(),
                savedKeeper.getStaffCode()
        );

        return savedKeeper;
    }

    @Transactional
    public Product importStock(InventoryDTO inventoryDTO) {

        log.info(
                "Bắt đầu nhập kho: sku={}, quantity={}, keeperId={}",
                inventoryDTO.getSku(),
                inventoryDTO.getQuantity(),
                inventoryDTO.getKeeperId()
        );

        try {
            WarehouseKeeper keeper = warehouseKeeperRepository.findById(inventoryDTO.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Nhập kho thất bại: không tìm thấy nhân viên kho, keeperId={}", inventoryDTO.getKeeperId());
                        return new IllegalArgumentException("Không tìm thấy nhân viên kho");
                    });

            Product product = productRepository.findBySku(inventoryDTO.getSku())
                    .orElseThrow(() -> {
                        log.warn("Nhập kho thất bại: không tìm thấy sản phẩm, sku={}", inventoryDTO.getSku());
                        return new IllegalArgumentException("Không tìm thấy sản phẩm");
                    });

            productRepository.importStock(
                    inventoryDTO.getSku(),
                    inventoryDTO.getQuantity()
            );

            Product updatedProduct = productRepository.findBySku(inventoryDTO.getSku())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm sau khi nhập kho"));

            log.info(
                    "Nhập kho thành công: sku={}, productName={}, quantityAdded={}, currentQuantity={}, keeperId={}, keeperName={}",
                    updatedProduct.getSku(),
                    updatedProduct.getName(),
                    inventoryDTO.getQuantity(),
                    updatedProduct.getQuantity(),
                    keeper.getId(),
                    keeper.getFullName()
            );

            return updatedProduct;

        } catch (DataAccessException e) {
            log.error(
                    "Lỗi hệ thống khi nhập kho: sku={}, quantity={}, keeperId={}",
                    inventoryDTO.getSku(),
                    inventoryDTO.getQuantity(),
                    inventoryDTO.getKeeperId(),
                    e
            );

            throw e;
        }
    }

    @Transactional
    public Product exportStock(InventoryDTO inventoryDTO) {

        log.info(
                "Bắt đầu xuất kho: sku={}, quantity={}, keeperId={}",
                inventoryDTO.getSku(),
                inventoryDTO.getQuantity(),
                inventoryDTO.getKeeperId()
        );

        try {
            WarehouseKeeper keeper = warehouseKeeperRepository.findById(inventoryDTO.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Xuất kho thất bại: không tìm thấy nhân viên kho, keeperId={}", inventoryDTO.getKeeperId());
                        return new IllegalArgumentException("Không tìm thấy nhân viên kho");
                    });

            Product product = productRepository.findBySku(inventoryDTO.getSku())
                    .orElseThrow(() -> {
                        log.warn("Xuất kho thất bại: không tìm thấy sản phẩm, sku={}", inventoryDTO.getSku());
                        return new IllegalArgumentException("Không tìm thấy sản phẩm");
                    });

            if (inventoryDTO.getQuantity() > product.getQuantity()) {
                log.warn(
                        "Xuất kho thất bại: số lượng xuất vượt quá tồn kho, sku={}, requestQuantity={}, currentQuantity={}",
                        inventoryDTO.getSku(),
                        inventoryDTO.getQuantity(),
                        product.getQuantity()
                );

                throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại");
            }

            int affectedRows = productRepository.exportStock(
                    inventoryDTO.getSku(),
                    inventoryDTO.getQuantity()
            );

            if (affectedRows == 0) {
                log.warn(
                        "Xuất kho thất bại: không thể cập nhật tồn kho, sku={}, quantity={}",
                        inventoryDTO.getSku(),
                        inventoryDTO.getQuantity()
                );

                throw new IllegalArgumentException("Không thể xuất kho");
            }

            Product updatedProduct = productRepository.findBySku(inventoryDTO.getSku())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm sau khi xuất kho"));

            log.info(
                    "Xuất kho thành công: sku={}, productName={}, quantityExported={}, currentQuantity={}, keeperId={}, keeperName={}",
                    updatedProduct.getSku(),
                    updatedProduct.getName(),
                    inventoryDTO.getQuantity(),
                    updatedProduct.getQuantity(),
                    keeper.getId(),
                    keeper.getFullName()
            );

            return updatedProduct;

        } catch (DataAccessException e) {
            log.error(
                    "Lỗi hệ thống khi xuất kho: sku={}, quantity={}, keeperId={}",
                    inventoryDTO.getSku(),
                    inventoryDTO.getQuantity(),
                    inventoryDTO.getKeeperId(),
                    e
            );

            throw e;
        }
    }

    public List<Product> getLowStockProducts() {

        log.info("Bắt đầu kiểm kê sản phẩm sắp hết hàng, ngưỡng quantity < 5");

        List<Product> products = productRepository.findByQuantityLessThan(5L);

        log.info("Kiểm kê hoàn tất: totalLowStockProducts={}", products.size());

        return products;
    }
}