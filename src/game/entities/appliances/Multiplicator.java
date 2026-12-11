package game.entities.appliances;

import java.awt.image.BufferedImage;

import game.core.Game;
import game.core.World;

public class Multiplicator extends Appliance {

	public Multiplicator(int x, int y) {
		super(x, y, 3*World.T/2, 3*World.T/2, new String[]{"p,q","p-1,q-1"});
		
		applianceOff = Game.sheet.getSprite(0, 192, 48, 48);
				
		applianceOn = new BufferedImage[4];
		applianceOn[0] = Game.sheet.getSprite(48, 192, 48, 48);
		applianceOn[1] = Game.sheet.getSprite(96, 192, 48, 48);
		applianceOn[2] = Game.sheet.getSprite(144, 192, 48, 48);
		applianceOn[3] = Game.sheet.getSprite(192, 192, 48, 48);
		
	}

	@Override
	protected String createFinishedRecipe() {
		switch (getRecipeId()) {
			case 0:
				return "n";
			case 1:
				return "fi";
		}
		return "";
	}

}
