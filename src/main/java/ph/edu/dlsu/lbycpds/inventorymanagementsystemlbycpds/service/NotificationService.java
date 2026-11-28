package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.service;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.Product;

public class NotificationService {
    public boolean isLowStock(Product product) {
        return product.getQuantity() <= product.getReorderThreshold();
    }
}