package game.entities;

import static game.core.Game.boolToInt;
import static game.core.Game.lerp_t;
import static game.core.World.getColidingEntityOnList;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import game.core.Camera;
import game.core.Keys;
import game.core.Game;
import game.core.World;
import game.entities.appliances.Appliance;
import game.entities.appliances.ApplianceState;

public class Player extends Entity {

	public final int interactionRange = World.T;
	private int dx, dy;
	
	private double vx = 0, vy = 0, vel = 7.5;
	private boolean canInteract = true;
	
	private int curImage = 0, imageTick = 0, imageCoolDown = 5;

	private int imageSide = 1; // -1 --> left and 1 --> right
	
	public static BufferedImage playerSprites[] = {
		Game.sheet.getSprite(0,0,32,32),
		Game.sheet.getSprite(0,32,32,32),
		Game.sheet.getSprite(0,0,32,32),
		Game.sheet.getSprite(0,64,32,32)
	};
	
	public static BufferedImage playerSpritesHolding[] = {
		Game.sheet.getSprite(32, 0,32,32),
		Game.sheet.getSprite(32,32,32,32),
		Game.sheet.getSprite(32, 0,32,32),
		Game.sheet.getSprite(32,64,32,32)
	};
	
	private Ingredient held;
	
	public Player(int x, int y) {
		super(x, y, World.T, World.T);
		
		// start looking down
		dx = 0;
		dy = 1;
		
	}
	
	public void interact() {
		Rectangle interactionRect = new Rectangle((int)(x+w/2+dx*interactionRange), (int)(y+h/2+dy*interactionRange), 1, 1);
		
		// appliance interactions //
		
		Appliance ap = getColidingEntityOnList(interactionRect, World.appliances);
		
		if (ap != null) {
			switch(ap.getState()) {
				case ApplianceState.COOKING:
					break;
				
				case ApplianceState.EMPTY: 
					if (held != null && ap.addIngredient(held)) {
						held = null; // if succesfully added ingredient
					}
					break;
				case ApplianceState.FINISHED:
					if (held == null) {
						held = ap.getFinishedItem(this);
						return;
					}
					
					break;
			}
		}
		
		// ingredient capabilities //
		if (held == null) {
			Dispenser di = getColidingEntityOnList(interactionRect, World.dispensers);
			
			if (di != null && di.isAvailable()) {
				held = di.dispenseIngredient(this);
				return;
			}
			
			Ingredient grabableObj = getColidingEntityOnList(interactionRect, World.grabables);
			
			if (grabableObj != null && grabableObj.isBeingHeld() == false) {
				grabableObj.setHolder(this);
				held = grabableObj;
				return;
			}
		} else {
			
			if (World.reciever.getColision().intersects(interactionRect) && World.reciever.recieveItem(held)) {
				held = null;
				return;
			}
			
			
			// place held object
			int placex = (dx < 0) ? (int)x + dx*held.w : (int)x+dx*w;
			int placey = (dy < 0) ? (int)y + dy*held.h : (int)y+dy*h;
			
			if (held.place(this, placex, placey) == true) {
				held = null;// successfully placed
			}
		}

		
		
	}
	
	@Override
	public void tick() {
		
		if (held != null && Keys.XKey == true) {
			held = null;
			return;
		}
		
		if (Keys.ZKey == true && canInteract == true) {
			interact();
			canInteract = false;
			
		} else if (Keys.ZKey == false) {
			canInteract = true;
		}

		double desiredVx = (boolToInt(Keys.RightKey)-boolToInt(Keys.LeftKey))*vel;
		double desiredVy = (boolToInt(Keys.DownKey)-boolToInt(Keys.UpKey))*vel;
		
		vx = lerp_t(vx, desiredVx, 0.5, 0.1);
		vy = lerp_t(vy, desiredVy, 0.5, 0.1);

		if (Math.abs(desiredVx) + Math.abs(desiredVy) > 0) {
			// is moving
			
			dx = (int) Math.signum(desiredVx);
			dy = (int) Math.signum(desiredVy);
			
			if (imageTick++ >= imageCoolDown) {
				
				curImage = (curImage+1) % playerSprites.length;
				
				imageTick = 0;
			}
			if (dx != 0) {
				imageSide = dx;
			}
		} else {
			// is not moving
			
			curImage = 0;
		}
		
		if (World.isColidingBox((int)(x+vx),(int)y,w,h)) {
			// make more precise checks for colision when close to object
			for (int i = 0; i < Math.abs((int)(vx)); i++) {
				if (World.isColidingBox((int)(x+Math.signum(vx)),(int)y,w,h) == false) {
					x += Math.signum(vx);
				} else {
					vx = 0;
				}
			}
		} else {
			// just move
			x += vx;
		}
		
		if (World.isColidingBox((int)x,(int)(y+vy),w,h)) {
			// make more precise checks for colision when close to object
			for (int i = 0; i < Math.abs((int)(vy)); i++) {
				if (World.isColidingBox((int)x,(int)(y+Math.signum(vy)),w,h) == false) {
					y += Math.signum(vy);
				} else {
					vy = 0;
				}
			}
		} else {
			// just move
			y += vy;
		}
		
		if (held != null) {
			held.moveToHolder(0, -(held.h-4));
		}
		
	}

	@Override
	public void render(Graphics g) {
		g.setColor(Color.yellow);
		if (held != null) {
			held.render(g);
			
			switch(imageSide) {
			case 1:
				Camera.drawImageInCamera(playerSpritesHolding[curImage], (int)x+w, (int)y, -w, h, g);
				break;
			case -1:
				Camera.drawImageInCamera(playerSpritesHolding[curImage], (int)x, (int)y, w, h, g);
				break;
			}
		} else {
			switch(imageSide) {
			case 1:
				Camera.drawImageInCamera(playerSprites[curImage], (int)x+w, (int)y, -w, h, g);
				break;
			case -1:
				Camera.drawImageInCamera(playerSprites[curImage], (int)x, (int)y, w, h, g);
				break;
			}
		}
		
	}
	
	

}
