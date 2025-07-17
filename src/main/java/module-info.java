module com.mycompany {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires com.zaxxer.hikari;
    
    opens com.mycompany.controlls to javafx.fxml;
    opens com.mycompany.models to javafx.base;
    
    exports com.mycompany;
    exports com.mycompany.controlls;
    exports com.mycompany.models;
    exports com.mycompany.preConfig.sizes;
    exports testClass;
}
