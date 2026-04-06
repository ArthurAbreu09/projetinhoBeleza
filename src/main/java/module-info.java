module org.example.demo1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires atlantafx.base;
    requires jbcrypt;

    opens org.example.demo1 to javafx.fxml;
    exports org.example.demo1;
}