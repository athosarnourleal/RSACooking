package game.entities.appliances;


import java.awt.image.BufferedImage;

import game.core.Game;
import game.core.World;

public class Modulator extends Appliance {

	public Modulator(int x, int y) {
		super(x, y, World.T*3/2, World.T*3/2, new String[]{"C^d,n","M^e,n"});

		applianceOff = Game.sheet.getSprite(64, 96, 48, 48);
		
		applianceOn = new BufferedImage[1];
		applianceOn[0] = Game.sheet.getSprite(64, 144, 48, 48);
	}

	
	@Override
	protected String createFinishedRecipe() {
		
		switch (getRecipeId()) {
			case 0:
				return "M";
			case 1:
				return "C";
		}

		return "";
	}

}
