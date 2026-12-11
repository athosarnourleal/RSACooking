package game.entities.appliances;

import java.awt.image.BufferedImage;

import game.core.Game;
import game.core.World;

public class Powerer extends Appliance {

	public Powerer(int x, int y) {
		super(x, y, World.T, World.T*3/2, new String[]{"M,e", "C,d"});

		applianceOff = Game.sheet.getSprite(176, 96, 32, 48);
		
		applianceOn = new BufferedImage[3];
		applianceOn[0] = Game.sheet.getSprite(208, 96, 32, 48);
		applianceOn[1] = Game.sheet.getSprite(176, 144, 32, 48);
		applianceOn[2] = Game.sheet.getSprite(208, 144, 32, 48);
		
	}

	@Override
	protected String createFinishedRecipe() {

		switch (getRecipeId()) {
			case 0:
				return "M^e";
			case 1:
				return "C^d";
		}
		
		return "";
	}

}
