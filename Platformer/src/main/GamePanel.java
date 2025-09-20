package main;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import input.KeyboargInput;

public class GamePanel extends JPanel {
	
	private Game game;
	
	public GamePanel(Game game) {
		this.game = game;
		setPreferredSize(new Dimension(1280, 600));
		setFocusable(true);
		addKeyListener(new KeyboargInput(this));
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		game.render(g);
	
	}

	public Game getGame() {
		return game;
	}
}
