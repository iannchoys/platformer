package main;

import javax.swing.JFrame;

public class GameFrame extends JFrame {
	public GameFrame(GamePanel gamePanel) {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		add(gamePanel);
		pack();
		setVisible(true);
	}
}
