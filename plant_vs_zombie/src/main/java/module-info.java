module org.example.plant_vs_zombie {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.media;
    requires java.sql;
    requires java.smartcardio;

    opens Main to javafx.fxml;
    opens View.Menu to javafx.fxml;
    opens View.Map to javafx.fxml;
    opens View.Chapters to javafx.fxml;


    exports Main;
    exports View.Menu;
    exports View.Map;
    exports View.Chapters;


}