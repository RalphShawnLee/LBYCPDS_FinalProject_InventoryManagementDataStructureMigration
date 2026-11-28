package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.Supplier;

import java.util.List;

public interface SupplierRepository {
    List<Supplier> findAll();

    void save(Supplier supplier);

    void update(Supplier supplier);
}
