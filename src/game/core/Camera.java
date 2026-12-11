package game.core;

import static game.core.Game.lerp;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import game.entities.Entity;

public class Camera {
	
	public static Rectangle camRect = new Rectangle(0, 0, 0, 0);
	private static Entity followObject;
	
	public Camera(int screenW, int screenH) {
		camRect = new Rectangle(0,0,screenW, screenH);
	}
	
	public static void setFollowObject(Entity newfollowObject) {
		followObject = newfollowObject;
	}
	public static void removeFollowObject() {
		followObject = null;
	}

	public static boolean inBounds(Rectangle r) {
		return camRect.intersects(r);
	}
	
	public static boolean inBounds(int objX, int objY, int objW, int objH) {
		return !(objX > camRect.x+camRect.width || objY > camRect.y+camRect.height || objX + objW < camRect.x || objY + objH < camRect.y);
	}
	
	public static boolean lineInBounds(int sx, int sy, int ex, int ey) {
		if (ex < sx) {
			int aux = sx;
			sx = ex;
			ex = aux;
		}
		if (ey < sy) {
			int aux = sy;
			sy = ey;
			ey = aux;
		}
		
		// checks bounds without creating Rectangle Object
		return !(sx > camRect.x+camRect.width || sy > camRect.y+camRect.height || sx + Math.abs(ex-sx) < camRect.x || sy + Math.abs(ey-sy) < camRect.y);
	}

	public static void fillRectInCamera(int objX, int objY, int objW, int objH, Graphics g) {
		if (inBounds(objX, objY, objW, objH) == false) {
			return;
		}
		g.fillRect((int)(objX - camRect.x), (int)(objY - camRect.y), objW, objH);
	}


	public static void drawStringInCamera(String text, int objX, int objY, Graphics g) {
		if (inBounds(objX, objY, g.getFontMetrics().getHeight(), g.getFontMetrics().stringWidth(text)) == false) {
			return;
		}
		g.drawString(text ,(int)(objX - camRect.x), (int)(objY - camRect.y));
	}

	public static void drawStringFromCenterInCamera(String text, int objX, int objY, Graphics g) {
		int w = g.getFontMetrics().stringWidth(text);
		objX -= w/2;
		if (inBounds(objX, objY, g.getFontMetrics().getHeight(), w) == false) {
			return;
		}
		
		g.drawString(text ,(int)(objX - camRect.x), (int)(objY - camRect.y));
	}
	
	public static void drawImageInCamera(BufferedImage img, int objX, int objY, int objW, int objH, Graphics g) {
		if (objW < 0) {
			if (inBounds(objX+objW, objY, objW*-1, objH) == false) {
				return;
			}
		} else {
			if (inBounds(objX, objY, objW, objH) == false) {
				return;
			}
		}
		
		g.drawImage(img, (int)(objX - camRect.x), (int)(objY - camRect.y), objW, objH, null);
	}
	
	public static void drawRectInCamera(int objX, int objY, int objW, int objH, Graphics g) {
		if (inBounds(objX, objY, objW, objH) == false) {
			return;
		}
		g.drawRect((int)(objX - camRect.x), (int)(objY - camRect.y), objW, objH);
	}
	
	public static void drawLineInCamera(int sx, int sy, int ex, int ey, Graphics g) {
		if (lineInBounds(sx, sy, ex, ey) == false) {
			return;
		}
		g.drawLine((int)(sx - camRect.x), (int)(sy - camRect.y),(int)(ex - camRect.x), (int)(ey - camRect.y));
	}
	
	public void moveCamera() {
		if (followObject != null) {
			// follow followObject

			int desiredX = (int)(followObject.getX()+followObject.getWidth()/2) - camRect.width/2;
			int desiredY = (int)(followObject.getY()+followObject.getHeight()/2) - camRect.height/2;
			
			camRect.x = (int)lerp(camRect.x, desiredX, 0.5);
			camRect.y = (int)lerp(camRect.y, desiredY, 0.5);

			camRect.x = Math.clamp(camRect.x, 0, World.worldW-camRect.width);
			camRect.y = Math.clamp(camRect.y, 0, World.worldH-camRect.height);
		}
		
	}
	
}
