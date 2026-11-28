package ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;

import ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);

    void save(User user);
}
