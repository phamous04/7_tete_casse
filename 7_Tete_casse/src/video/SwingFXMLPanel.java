package video;

import java.awt.Color;
import java.awt.Container;
import java.beans.PropertyChangeEvent;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javafx.application.Platform;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.text.*;
import javafx.util.Duration;

public class SwingFXMLPanel extends JFXPanel{
	
    
    @FXML
    private MediaView mediaView;

    @FXML
    private Button playButton, pauseButton, resetButton;

    @FXML
    private Slider volumeSlider;

    private File file;
    private Media media;
    private MediaPlayer mediaPlayer;
    private AnchorPane rootPane;

	
	
	public SwingFXMLPanel() {
        init();
    }
	
	private void init() {
		rootPane = new AnchorPane();
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Scene.fxml"));
        loader.setRoot(rootPane);
        try {
            loader.load();
        } catch (IOException ex) {
            Logger.getLogger(SwingFXMLPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
        rootPane = loader.getRoot();
        Platform.runLater(this::createScene);
        
    }
 
	
    private void createScene() {
        Scene scene = new Scene(rootPane);
        setScene(scene);
    }
}
	
