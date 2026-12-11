package game.entities;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import game.core.Camera;
import game.core.Game;
import game.core.World;
import game.entities.appliances.Appliance;

public class Ingredient extends Entity {

	public static BufferedImage itemBg = Game.sheet.getSprite(0, 96, 32, 32);
	public static BufferedImage itemBgBroken = Game.sheet.getSprite(32, 96, 32, 32);
	
	public static BufferedImage[] ingredientSprites = null;
	
	public static String[] itemName = {
		"M",
		"C",
		"q",
		"p",
		"e",
		"d",
		"n",
		"fi",
		"M^e",
		"C^d",
		"p-1",
		"q-1"
	};
	
	private int itemID;
	private Block colisionBlock;
	protected Entity holder;
	
	private double dy = 0, dyAngle = 0, dyAngularSpeed = 0.01, dyRange = 3;

	public Ingredient(int x, int y,int ID) {
		super(x, y, World.T, World.T);
		
		colisionBlock = new Block((int)x, (int)y, w, h);
		World.blocks.add(colisionBlock);
		
		this.itemID = ID;
		
		if (ingredientSprites == null) {
			throw new RuntimeException("Ingredient sprites must be loaded before any ingredient is initialized");
		}
	}
	public Ingredient(int x, int y, String name) {
		super(x, y, World.T, World.T);
		
		colisionBlock = new Block((int)x, (int)y, w, h);
		World.blocks.add(colisionBlock);
		
		this.itemID = findID(name);
		
		if (ingredientSprites == null) {
			throw new RuntimeException("Ingredient sprites must be loaded before any ingredient is initialized");
		}
	}
	
	public static int findID(String name) {
		if (name == null || name.equals("")) {
			return -1;
		}
		for (int i = 0; i < itemName.length; i++) {
			if (name.equals(itemName[i])) {
				return i;
			}
		}
		throw new RuntimeException("the name {"+name+"} does not exist within the possible ingredients");
		
	}
	
	public static void loadSprites() {
		if (ingredientSprites != null) 
			throw new RuntimeException("ingredient sprites were already loaded");
		
		ingredientSprites = new BufferedImage[itemName.length];
		
		final int startX = 64, startY = 0,rowWidth = 4, spriteLado = 32;
		
		for (int i = 0;i < itemName.length; i++) {
			int yy = (int)(i/rowWidth);
			int xx = i % rowWidth;
			
			ingredientSprites[i] = Game.sheet.getSprite(startX+xx*spriteLado, startY+yy*spriteLado, spriteLado, spriteLado);
		}
	}
	
	public int getId() {
		return itemID;
	}

	public String getName() {
		return itemName[itemID];
	}
	
	public boolean isBeingHeld() {
		return (holder != null);
	}
	
	public void setHolder(Entity holder) {
		this.holder = holder;
		World.blocks.remove(colisionBlock); // remove colision
		World.removeEntity(this);
	}
	
	public boolean place(Entity holder, int x, int y) {
		if (holder == null || holder != this.holder)
			return false;

		Rectangle r1 = new Rectangle(x+w/2,y+h/2,1,1);
		
		Appliance a = World.getColidingEntityOnList(r1, World.appliances);
		if (a != null && a.addIngredient(this) == true) {
			World.removeEntity(this);
			return true;
		}
		
		// place in ground
		if (World.isColidingBox(x,y,w,h) == true) {
			return false;		
		}
		
		this.x = x;
		this.y = y;
		colisionBlock.x = x;
		colisionBlock.y = y;

		this.holder = null;
		World.blocks.add(colisionBlock);
		World.addEntity(this);
		
		updateColision();
		
		return true;
	}
	
	public void moveToHolder(int xoff, int yoff) {
		if (holder == null) 
			return;
		
		this.x = holder.getX()+xoff;
		this.y = holder.getY()+yoff;
	}

	@Override
	public void tick() {
		dy = Math.sin(Math.PI*dyAngle) * dyRange;
		dyAngle += dyAngularSpeed;
		if (dyAngle > 2) {
			dyAngle -= 2;
		}
	}

	int tickimg = 0;
	
	@Override
	public void render(Graphics g) {
		if (itemID == -1) {
			Camera.drawImageInCamera(itemBgBroken, (int)x, (int)(y+dy), w, h, g);
			
		} else {
			Camera.drawImageInCamera(itemBg, (int)x, (int)(y+dy), w, h, g);
			Camera.drawImageInCamera(ingredientSprites[itemID], (int)x, (int)(y+dy), w, h, g);
		}

	}
	
}
