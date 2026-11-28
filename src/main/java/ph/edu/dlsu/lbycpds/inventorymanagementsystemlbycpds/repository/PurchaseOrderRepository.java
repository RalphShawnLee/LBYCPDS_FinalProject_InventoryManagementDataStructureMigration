package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderRepository {
    List<PurchaseOrder> findAll();

    void save(PurchaseOrder purchaseOrder);
}
