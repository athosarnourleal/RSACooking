package game.entities.appliances;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import game.core.Camera;
import game.core.Game;
import game.core.World;
import game.entities.Block;
import game.entities.Entity;
import game.entities.Ingredient;

public abstract class Appliance extends Entity {

	private int timer = 0;
	private Block colision;
	
	protected ApplianceState state;

	protected String curRecipe = "";
	private String[] possibleRecipes;
	
	public BufferedImage applianceOff;
	public BufferedImage applianceOn[];
	private int curFrame = 0, frameTime = 10, frameTick = 0;
	
	public int cookingTime = 5*Game.FPS;
	
	private double squishAngle = 0, squishVel = 0.05, squishMax = 3;
	
	public Appliance(int x, int y, int w, int h, String[] recipes) {
		super(x, y, w, h);
		
		

		state = ApplianceState.EMPTY;
		this.possibleRecipes = recipes;
		
		colision = new Block(x, y, w, h);
		World.blocks.add(colision);
		
	}
	
	public void setTimer(int timer) {
		this.timer = timer;
		state = ApplianceState.COOKING;
	}
	
	public int getTimer() {
		return timer;
	}
	
	public ApplianceState getState() {
		return state;
	}
	

	protected boolean isIngredientInRecipe(String ingredient, String recipe) {
		int last = 0;
		for (int i = 0; i < recipe.length(); i++) {
			if (recipe.charAt(i) == ',') {
				if (ingredient.equals(recipe.subSequence(last, i))) {
					return true;
				}
				last = i+1;
			}
		}
		if (ingredient.equals((String)recipe.subSequence(last, recipe.length()))) {
			return true;
		}
		return false;
	}
	
	protected boolean isRecipeEqual(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}
		
		int last = 0;
		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) == ',') {
				if (isIngredientInRecipe((String)s1.subSequence(last, i), s2) == false) {
					return false;
				}
				
				last = i+1;
			}
		}
		if (isIngredientInRecipe((String)s1.subSequence(last, s1.length()), s2) == false) {
			return false;
		}
		
		return true;
	}
	
	protected int getRecipeId() {
		
		for (int i = 0; i < possibleRecipes.length; i++) {
			if (isRecipeEqual(possibleRecipes[i],curRecipe)) {
				return i;
			}
		}
		
		return -1;
	}
	
	protected boolean isRecipeDone() {
		// considering all recipes have the same length.
		
		int sizeCur = 1;
		for (char c : curRecipe.toCharArray()) {
			if (c == ',') {
				sizeCur++;
			}
		}
		
		int sizeRecipe = 1;
		for (char c : possibleRecipes[0].toCharArray()) {
			if (c == ',') {
				sizeRecipe++;
			}
		}
		
		return (sizeCur >= sizeRecipe);
	}
	
	private boolean isIngredientValid(String ingred) {
		for (int i = 0; i < possibleRecipes.length; i++) {
			if (possibleRecipes[i].contains(ingred)) {
				return true;
			}
		}
		
		return false;
	}

	protected abstract String createFinishedRecipe();
	
	/*
	addIngredient returns false when the item cant be added
	 */
	public boolean addIngredient(Ingredient ingred) {
		if (state != ApplianceState.EMPTY || !isIngredientValid(ingred.getName()))
			return false;
		
		ingred.setHolder(null);// remove holder
		
		curRecipe = (curRecipe.isEmpty()) ? ingred.getName() : curRecipe +","+ ingred.getName();
		
		if (isRecipeDone())
			setTimer(cookingTime);
		
		return true;
	}
	
	
	public Ingredient getFinishedItem(Entity holder) {
		if (state != ApplianceState.FINISHED)
			throw new RuntimeException("cannot getFinishedItem() from a appliance thats not finished!");
		
		state = ApplianceState.EMPTY;
		
		Ingredient finished = new Ingredient((int)x, (int)y,createFinishedRecipe());
		finished.setHolder(holder);
		
		curRecipe = "";
		
		return finished;
	}

	@Override
	public void tick() {
		
		if (state == ApplianceState.COOKING) {
			if (frameTick++ > frameTime) {
				curFrame = (curFrame+1)%applianceOn.length;
				frameTick = 0;
			}
			
			squishAngle += squishVel;
			if (squishAngle >= 2) {
				squishAngle-= 2;
			}
			
		} else {
			curFrame = 0;
		}
		
		if (timer > 0) {
			timer--;

			if (timer == 0) {
				state = ApplianceState.FINISHED;
			}
		}
	}
	
	@Override
	public void render(Graphics g) {
		switch (state) {
			case ApplianceState.EMPTY:
				Camera.drawImageInCamera(applianceOff,(int)x, (int)y, w, h, g);
				
				if (curRecipe.isBlank() == false) {
					Camera.drawStringFromCenterInCamera(curRecipe, (int)(x+w/2), (int)(y+h), g);
				}
			break;
			case ApplianceState.COOKING:
				double squishW = Math.cos(squishAngle*Math.PI) * squishMax;
				double squishH = Math.sin(squishAngle*Math.PI) * squishMax;
				Camera.drawImageInCamera(applianceOn[curFrame],(int)(x-squishW), (int)(y-squishH), (int)(w+squishW*2), (int)(h+squishH*2), g);
			break;
			case ApplianceState.FINISHED:
				Camera.drawImageInCamera(applianceOff,(int)x, (int)y, w, h, g);
				Camera.drawStringFromCenterInCamera("!", (int)(x+w/2), (int)(y+h), g);
			break;
		}
		
	}
	
}
