package video;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;

/**
 * La classe "Controller" implémente l'interface Initializable pour contrôler
 * l'affichage et la lecture des vidéos.
 * 
 * @author Tin Pham
 *
 */
public class Controller implements Initializable {

	@FXML
	private MediaView mediaView;

	@FXML
	private Button playButton, pauseButton, resetButton;

	@FXML
	private Slider volumeSlider;

	private File file;
	private Media media;
	private MediaPlayer mediaPlayer;

	/**
	 * La méthode initialize() initialise la lecture de la vidéo.
	 * 
	 * @param arg0 L'URL de la ressource.
	 * @param arg1 Les ressources utilisées par l'interface utilisateur.
	 */
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		//file = new File(Controller.class.getClassLoader().getResource("Quick Ace.mp4").getFile());
		// media = new Media(file.toURI().toString());
		media = new Media(Controller.class.getClassLoader().getResource("Quick Ace.mp4").toString());
		mediaPlayer = new MediaPlayer(media);

		// mediaView = new MediaView();
		mediaView.setMediaPlayer(mediaPlayer);

		volumeSlider.setValue(mediaPlayer.getVolume() * 100);
		
		volumeSlider.valueProperty().addListener(new InvalidationListener() {

			@Override
			public void invalidated(Observable arg0) {
				mediaPlayer.setVolume(volumeSlider.getValue() / 100);
			}
		});

	}

	/**
	 * La méthode playMedia() lit la vidéo.
	 */
	public void playMedia() {
		mediaPlayer.play();
	}

	/**
	 * La méthode pauseMedia() met en pause la lecture de la vidéo.
	 */
	public void pauseMedia() {
		mediaPlayer.pause();
	}

	/**
	 * La méthode resetMedia() réinitialise la lecture de la vidéo à zéro.
	 */
	public void resetMedia() {

		if (mediaPlayer.getStatus() != MediaPlayer.Status.READY) {
			mediaPlayer.seek(Duration.seconds(0.0));
		}
	}
}