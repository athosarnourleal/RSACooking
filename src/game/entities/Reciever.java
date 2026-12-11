package game.entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Random;

import game.core.Camera;
import game.core.Game;
import game.core.World;

public class Reciever extends Entity {
	
	public BufferedImage sprite = Game.sheet.getSprite(256, 0, 64, 64);
	
	private String wantedItem;
	
	private int drawTime = 40*Game.FPS, drawTick = drawTime;
	
	private int score = 0;
	
	public Reciever(int x, int y) {
		super(x, y, World.T*2, World.T*2);
		
		World.blocks.add(new Block(x,y,w,h));
		
		nextItem();
		
		score = 0;
	}
	
	private void nextItem() {
		if (new Random().nextDouble() <= 0.5) {
			wantedItem = "fi";
		} else {
			wantedItem = "C";
		}
		
	}
	
	public boolean recieveItem(Ingredient i) {
		if (i.getName().equals(wantedItem)) {
			
			score +=2;
			drawTick = drawTime;
			nextItem();
			
			return true;
		}
		
		
		return false;
	}
	
	// roubado do source code do arduino(eu acho)
	public double map(double val, double inMin, double inMax, double outMin, double outMax) {
	  return outMin + ((val - inMin) * (outMax - outMin)) / (inMax - inMin);
	}
	
	@Override
	public void tick() {
		if (drawTick <= 0) {
			// lose
			if (--score < 0) {
				score = 0;
			}
			drawTick = drawTime;
			
			nextItem();
		} else {
			drawTick --;
		}
		
	}

	public final int barH = 68;
	public final Color barColor = new Color(255,0,77);

	@Override
	public void render(Graphics g) {
		Camera.drawImageInCamera(sprite, (int)x, (int)y, w, h, g);
		
		Camera.drawImageInCamera(
				Ingredient.ingredientSprites[Ingredient.findID(wantedItem)], 
				(int)x+w/2-World.T/2, (int)y+6, World.T, World.T, g
		);
		
		g.drawString("score: "+score, 0, 30);
		
		int progress = (int)map(drawTime-drawTick, 0, drawTime, 0, barH);
		
		
		g.setColor(barColor);
		Camera.fillRectInCamera((int)x+108, (int)y+44+progress, 10, barH-progress, g);
	}

}
