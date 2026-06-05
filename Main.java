import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    VBox morningBox = new VBox(5);
    VBox noonBox = new VBox(5);
    VBox eveningBox = new VBox(5);
    VBox nightBox = new VBox(5);

    @Override
    public void start(Stage stage) {

        Label title = new Label("Medicine Reminder Application");

        addField(morningBox);
        addField(noonBox);
        addField(eveningBox);
        addField(nightBox);

        Button addMorning = new Button("Add");
        addMorning.setOnAction(e -> addField(morningBox));

        Button addNoon = new Button("Add");
        addNoon.setOnAction(e -> addField(noonBox));

        Button addEvening = new Button("Add");
        addEvening.setOnAction(e -> addField(eveningBox));

        Button addNight = new Button("Add");
        addNight.setOnAction(e -> addField(nightBox));

        Button back = new Button("Back");
        Button next = new Button("Next");

        StackPane page1 = new StackPane();
        StackPane page2 = new StackPane(new Label("Next Page"));

        VBox content1 = new VBox(10);
        content1.getChildren().addAll(
                title,

                new Label("Morning"),
                morningBox,
                addMorning,

                new Label("Noon"),
                noonBox,
                addNoon,

                new Label("Evening"),
                eveningBox,
                addEvening,

                new Label("Night"),
                nightBox,
                addNight
        );

        BorderPane layout1 = new BorderPane();
        layout1.setCenter(content1);

        HBox navButtons = new HBox(10);
        navButtons.getChildren().addAll(back, next);
        navButtons.setAlignment(Pos.BOTTOM_RIGHT);
        navButtons.setStyle("-fx-padding: 10;");

        layout1.setBottom(navButtons);

        StackPane root = new StackPane();
        root.getChildren().add(layout1);

        Scene scene = new Scene(root, 400, 600);

        next.setOnAction(e -> {
            root.getChildren().clear();
            root.getChildren().add(page2);
        });

        back.setOnAction(e -> {
            root.getChildren().clear();
            root.getChildren().add(layout1);
        });

        stage.setScene(scene);
        stage.setTitle("Medicine Reminder");
        stage.show();
    }

    private void addField(VBox box) {
        TextField tf = new TextField();
        tf.setPromptText("Medicine name");
        box.getChildren().add(tf);
    }

    public static void main(String[] args) {
        launch();
    }
}