package game.entities.appliances;

import java.awt.image.BufferedImage;

import game.core.Game;
import game.core.World;

public class Subtractor extends Appliance {
	
	public Subtractor(int x, int y) {
		super(x, y, World.T, World.T*3/2, new String[]{"q","p"});

		applianceOff = Game.sheet.getSprite(112, 96, 32, 48);
		
		applianceOn = new BufferedImage[3];
		applianceOn[0] = Game.sheet.getSprite(144,  96, 32, 48);
		applianceOn[1] = Game.sheet.getSprite(112, 144, 32, 48);
		applianceOn[2] = Game.sheet.getSprite(144, 144, 32, 48);
	}

	@Override
	protected String createFinishedRecipe() {
		return curRecipe+"-1";
	}
}
