package curling;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class FenetreGraphiques extends JFrame {

	private JPanel contentPane;

	/**
	 * Create the frame.
	 */
	public FenetreGraphiques() {
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setBounds(100, 100, 1000, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		Graphiques graphiqueVitX = new Graphiques();
		graphiqueVitX.setBounds(10, 50, 464, 300);
		contentPane.add(graphiqueVitX);

		// graphiqueVitX.addPropertyChangeListener(new PropertyChangeListener() {
		// 	public void propertyChange(PropertyChangeEvent evt) {
		// 		if (evt.getPropertyName().equals("vitesseX")) {
		// 			graphiqueVitX.setEnCoursDAnimation(true);
				

		// 		}else{
		// 			graphiqueVitX.setEnCoursDAnimation(false);
					
		// 		}
		// 	}
		// });

		Graphiques graphiquesAccX = new Graphiques();
		graphiquesAccX.setBounds(10, 400, 464, 300);
		contentPane.add(graphiquesAccX);

		Graphiques graphiqueVitY = new Graphiques();
		graphiqueVitY.setBounds(510, 50, 464, 300);
		contentPane.add(graphiqueVitY);

		Graphiques graphiquesAccY = new Graphiques();
		graphiquesAccY.setBounds(510, 400, 464, 300);
		contentPane.add(graphiquesAccY);

		JLabel lblVitX = new JLabel("Vitesse (x)");
		lblVitX.setHorizontalAlignment(SwingConstants.CENTER);
		lblVitX.setBounds(10, 11, 464, 28);
		contentPane.add(lblVitX);

		JLabel lblVitY = new JLabel("Vitesse (y)");
		lblVitY.setHorizontalAlignment(SwingConstants.CENTER);
		lblVitY.setBounds(510, 11, 464, 28);
		contentPane.add(lblVitY);

		JLabel lblAccX = new JLabel("Accélération (x)");
		lblAccX.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccX.setBounds(10, 361, 464, 28);
		contentPane.add(lblAccX);

		JLabel lblAccY = new JLabel("Accélération (y)");
		lblAccY.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccY.setBounds(510, 361, 464, 28);
		contentPane.add(lblAccY);
	}
}
