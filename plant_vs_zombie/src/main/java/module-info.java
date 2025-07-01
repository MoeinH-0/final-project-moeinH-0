module org.example.plant_vs_zombie {
    requires javafx.controls;
    requires javafx.fxml;

    opens Main to javafx.fxml;
    opens View.Menu to javafx.fxml;

    exports Main;
    exports View.Menu;

}