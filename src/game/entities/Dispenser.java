package game.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import game.core.Camera;
import game.core.Game;
import game.core.World;

public class Dispenser extends Entity {

	private int itemId;
	
	private int curFrame = 0,frameTick = 0, frameTime = Game.FPS/10;
	
	private Block myColision;
	
	private BufferedImage dispenserSprites[] = {
		Game.sheet.getSprite(0, 128, 32, 32),
		Game.sheet.getSprite(32, 128, 32, 32),
		Game.sheet.getSprite(0, 160, 32, 32),
		Game.sheet.getSprite(32, 160, 32, 32)
	};
	
	public Dispenser(int x, int y,String itemName) {
		super(x, y, World.T, World.T);
		
		myColision = new Block(x, y, w, h);
		World.blocks.add(myColision);
		
		itemId = Ingredient.findID(itemName);
	}

	public boolean isAvailable() {
		return (curFrame == 0);
	}
	
	public Ingredient dispenseIngredient(Entity holder) {
		
		curFrame = dispenserSprites.length-1;
		frameTick = 0;
		
		Ingredient i = new Ingredient((int)x+30,(int)y, itemId);
		i.setHolder(holder);
		
		return i;
	}
	
	@Override
	public void tick() {
		if (curFrame > 0) {
			if (frameTick >= frameTime) {
				curFrame--;
				frameTick = 0;
				
			} else {
				frameTick++;
				
			}
		}
	}

	@Override
	public void render(Graphics g) {
		Camera.drawImageInCamera(dispenserSprites[curFrame], (int)x, (int)y, w, h, g);
		if (curFrame <= 1) {
			Camera.drawImageInCamera(Ingredient.ingredientSprites[itemId], (int)x, (int)y, w, h, g);
		}
	}

}
