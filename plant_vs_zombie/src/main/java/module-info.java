module org.example.plant_vs_zombie {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.plant_vs_zombie to javafx.fxml;
    exports org.example.plant_vs_zombie;
}