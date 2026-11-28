module ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds {
    requires javafx.controls;
    requires javafx.fxml;


    opens ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.controller to javafx.fxml;
    exports ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds;
    exports ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.controller;
    exports ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.model;
    exports ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.service;
    exports ph.edu.dlsu.lbycpds.inventorymanagementsystemlbycpds.repository;
}