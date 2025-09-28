import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ScrollBarAndSliders extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Text to display
        Text text = new Text(20, 50, "JavaFX Programming");
        text.setStyle("-fx-font-size: 28px;");

        // Sliders for Red, Green, Blue, Opacity
        Slider slRed = createSlider(0, 255, 0);
        Slider slGreen = createSlider(0, 255, 0);
        Slider slBlue = createSlider(0, 255, 0);
        Slider slOpacity = createSlider(0, 1, 1); // opacity 0.0–1.0

        // Event listeners
        slRed.valueProperty().addListener(ov -> updateColor(text, slRed, slGreen, slBlue, slOpacity));
        slGreen.valueProperty().addListener(ov -> updateColor(text, slRed, slGreen, slBlue, slOpacity));
        slBlue.valueProperty().addListener(ov -> updateColor(text, slRed, slGreen, slBlue, slOpacity));
        slOpacity.valueProperty().addListener(ov -> updateColor(text, slRed, slGreen, slBlue, slOpacity));

        // Labeled sliders
        HBox redBox = new HBox(10, new Label("Red:"), slRed);
        HBox greenBox = new HBox(10, new Label("Green:"), slGreen);
        HBox blueBox = new HBox(10, new Label("Blue:"), slBlue);
        HBox opacityBox = new HBox(10, new Label("Opacity:"), slOpacity);

        // Layout
        VBox controls = new VBox(10, redBox, greenBox, blueBox, opacityBox);
        BorderPane pane = new BorderPane();
        pane.setTop(text);
        pane.setCenter(controls);

        // Scene and Stage
        Scene scene = new Scene(pane, 450, 250);
        primaryStage.setTitle("Four Sliders Color");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Create a slider with ticks
    private Slider createSlider(double min, double max, double value) {
        Slider slider = new Slider(min, max, value);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        return slider;
    }

    // Update text color
    private void updateColor(Text text, Slider r, Slider g, Slider b, Slider o) {
        Color color = Color.rgb(
                (int) r.getValue(),
                (int) g.getValue(),
                (int) b.getValue(),
                o.getValue()
        );
        text.setFill(color);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
