package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.StockMovement;

import java.util.List;

public interface StockMovementRepository {
    List<StockMovement> findAll();

    void save(StockMovement stockMovement);
}
