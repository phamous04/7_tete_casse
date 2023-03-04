/**
 * @author Tin
 *
 */
module module {
	exports interfaces;
	exports circuit;
	exports video;
	exports menu;
	exports selecteur_niveau;
	exports moteurPhysique;
	exports outils;
	exports peche;
	exports char_assaut;
	exports parametres;
	exports application;
	exports GestionDesFichiers;
	exports menus;
	exports curling;

	requires com.formdev.flatlaf;
	requires java.desktop;
	requires javafx.base;
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.media;
	
	opens video to javafx.fxml, javafx.controls, javafx.media;
	
	

}