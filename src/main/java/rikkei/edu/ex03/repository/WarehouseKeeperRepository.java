package rikkei.edu.ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rikkei.edu.ex03.model.entity.WarehouseKeeper;

public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
}