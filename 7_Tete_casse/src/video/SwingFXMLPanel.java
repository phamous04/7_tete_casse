package video;

import java.awt.Color;
import java.awt.Container;
import java.beans.PropertyChangeEvent;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javafx.application.Platform;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.text.*;

public class SwingFXMLPanel extends JFXPanel{
	
	@FXML
    private Button testButton;
    @FXML
    private TextField testTextField;
    @FXML
    private Label testLabel;
    private VBox pane;
	
	
	public SwingFXMLPanel() {
        init();
    }
	
	private void init() {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Scene.fxml"));
        loader.setController(this);
        try {
            loader.load();
        } catch (IOException ex) {
            Logger.getLogger(SwingFXMLPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
        pane = loader.getRoot();
        Platform.runLater(this::createScene);
    }
 
	
    private void createScene() {
        Scene scene = new Scene(pane);
        setScene(scene);
    }
 
    public Button getTestButton() {
        return testButton;
    }
 
    public TextField getTestTextField() {
        return testTextField;
    }
 
    public Label getTestLabel() {
        return testLabel;
    }
}
	
