package game.entities;

import java.awt.Graphics;
import java.awt.Rectangle;

public abstract class Entity {
	
	private Rectangle col;

	protected double x,y;
	protected int w,h;
	
	public Entity(int x, int y, int w, int h) {
		col = new Rectangle(x,y,w,h);
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
	}

	public double getX() {
		return x;
	}
	public double getY() {
		return y;
	}
	public double getWidth() {
		return w;
	}
	public double getHeight() {
		return h;
	}
	public Rectangle getColision() {
		return col;
	}
	
	public void updateColision() {
		col.x = (int)x;
		col.y = (int)y;
	}
	
	public void update() {
		tick();
		updateColision();
	}
	
	public abstract void tick();
	
	public abstract void render(Graphics g);
	
}
