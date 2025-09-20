package main;

import java.awt.Component;
import java.awt.Graphics;

import entities.Player;

public class Game implements Runnable {

	private GamePanel panel;
	private GameFrame frame;
	private Player player;
	private Thread gameThread;
	private final int FPS = 120;

	public Game() {
		player = new Player(50, 50, 50, 50);
		
		panel = new GamePanel(this);
		frame = new GameFrame(panel);
		panel.requestFocus();
		startGameLoop();
	}

	private void startGameLoop() {
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	public void render(Graphics g) {
		player.render(g);
	}
	
	public void update () {
		player.update();
	}

	@Override
	public void run() {
		//колво наносекунд, необходимое для отрисовки одного фрейма
		double timePerFrame = 1000000000.0 / FPS; 
		long lastFrame = System.nanoTime();
		long now = System.nanoTime();

		int frames = 0;
		long lastCheck = 0;  
		long newCheck = System.currentTimeMillis(); 

		while (true) {
			now = System.nanoTime();
			if (now - lastFrame >= timePerFrame) {
				panel.repaint();
				update();
				lastFrame = now;
				frames++;
			}
			newCheck = System.currentTimeMillis();
			if (newCheck - lastCheck >= 1000) {
				lastCheck = System.currentTimeMillis();
				System.out.println("FPS: " + frames);
				frames = 0;
			}
		}
	}

	public Player getPlayer() {
		return player;
	}
}
