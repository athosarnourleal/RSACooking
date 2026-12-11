package game.entities;

import static game.core.World.getColidingEntityOnList;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import game.core.Camera;
import game.core.Game;
import game.core.World;

public class Wall extends Entity {
	
	private boolean isBottomWall = false;

	public Block myBlock;
	
	private BufferedImage wallSprite = Game.sheet.getSprite(224, 0, 32, 32);
	private BufferedImage wallBottomSprite = Game.sheet.getSprite(224, 32, 32, 32);
	
	public Wall(int x, int y) {
		super(x, y, World.T, World.T);
		
		myBlock = new Block(x,y,w,h);
		World.blocks.add(myBlock);
	}
	
	public void checkIfBottom() {
		isBottomWall = (getColidingEntityOnList((int)x, (int)y+3, w, h, this, World.walls) == null);
	}

	@Override
	public void tick() {}

	@Override
	public void render(Graphics g) {
		if (isBottomWall == true) {
			Camera.drawImageInCamera(wallBottomSprite, (int)x, (int)(y), w, h, g);
		} else {
			Camera.drawImageInCamera(wallSprite, (int)x, (int)(y), w, h, g);
		}
	}

}
