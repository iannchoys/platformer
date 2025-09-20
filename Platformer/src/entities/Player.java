package entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import utils.LoadImages;
import static utils.Constants.PlayerAnimation.*;

public class Player extends Entity {
	
	private BufferedImage[][] animations;
	private int tick, index, speed = 15;
	private int playerAction = IDLE;
	private boolean up, down, left, right;
	private final float SPEED_VALUE = 2.2f;

	public Player(float x, float y, int width, int height) {
		super(x, y, width, height);
		LoadAnimations();
	}
	
	public void render (Graphics g) {
		g.drawImage(animations[playerAction][index], (int)x, (int)y, 128, 80, null);
	}
	
	public void update() {
		updateAnimation();
		updatePosition();
	}

	private void updatePosition() {
		if (left) {
			x -= SPEED_VALUE;
		} else if (right) {
			x += SPEED_VALUE;
		}
		
		if (up) {
			y -= SPEED_VALUE;
		} else if (down) {
			y += SPEED_VALUE;
		}
	}

	private void updateAnimation() {
		tick++;
		if (tick >= speed) {
			index++;
			tick = 0;
			if (index >= getNumOfPics(playerAction)) {
				index = 0;
			}
		}
		
	}

	private void LoadAnimations() {
		BufferedImage img = LoadImages.getSpriteImage();
		
		animations = new BufferedImage[9][6];
		
		for (int j = 0; j < animations.length; j++) {
			for (int i = 0; i < animations[j].length; i++) {
				animations[j][i] = img.getSubimage(i*64, j*40, 64, 40);
			}
		}
		
	}

	public boolean isUp() {
		return up;
	}

	public void setUp(boolean up) {
		this.up = up;
	}

	public boolean isDown() {
		return down;
	}

	public void setDown(boolean down) {
		this.down = down;
	}

	public boolean isLeft() {
		return left;
	}

	public void setLeft(boolean left) {
		this.left = left;
	}

	public boolean isRight() {
		return right;
	}

	public void setRight(boolean right) {
		this.right = right;
	}
	
	
	
	

}
