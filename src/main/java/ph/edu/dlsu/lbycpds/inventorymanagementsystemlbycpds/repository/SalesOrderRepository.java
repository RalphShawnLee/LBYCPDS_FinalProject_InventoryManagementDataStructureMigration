package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.SalesOrder;

import java.util.List;

public interface SalesOrderRepository {
    List<SalesOrder> findAll();

    void save(SalesOrder salesOrder);
}
