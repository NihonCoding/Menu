package menu;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main extends Application {
	
	private TextField outputTextField;
	private final ShadesOfGreen greenGenerator = new ShadesOfGreen();
	
	@Override
	public void start(Stage stage) throws IOException {
	BorderPane layout = new BorderPane();
	
	// Menu Bar
	MenuBar menuBar = new MenuBar();
	Menu fileMenu = new Menu("File");
	MenuItem dateTimeOption = new MenuItem("Date & Time");
	MenuItem printOption = new MenuItem("Print");
	MenuItem setGreenOption = new MenuItem("Green Shades");
	MenuItem exitOption = new MenuItem("Exit");
	fileMenu.getItems().addAll(dateTimeOption, printOption, setGreenOption, exitOption);	
	menuBar.getMenus().addAll(fileMenu);
	layout.setTop(menuBar);
	
	// Output Text Field
	outputTextField = new TextField();
	outputTextField.setEditable(false);
	layout.setCenter(outputTextField);
	
	//Event Handlers
	dateTimeOption.setOnAction(event -> {
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        outputTextField.setText("Current Date/Time: " + dateTime);
    });

	printOption.setOnAction(event -> {
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) { // true for append mode
            writer.write(dateTime + System.lineSeparator());
            outputTextField.appendText("\nDate/Time written to log.txt");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            outputTextField.appendText("\nError writing to file.");
        }
    });	
	
	setGreenOption.setOnAction(event -> {
		setRandomBackgroundColor(layout);
	});
	
	exitOption.setOnAction(event -> {
		Platform.exit();
	});

	// Set the scene
	Scene scene = new Scene(layout, 500, 500);
	stage.setScene(scene);
	stage.setTitle("JavaFX MenuBar");
	stage.show();

	}

	// Create background fill
    private void setRandomBackgroundColor(Region region) {
        Color color = greenGenerator.generateRandomShadeOfGreen();

        // option 1: set the fill on the root via a background color.
        region.setBackground(
                new Background(
                        new BackgroundFill(color, null, null)
                )
        );
    }
	
	public static void main(String[] args) {
		launch();

	}

}