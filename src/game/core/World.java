package game.core;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;

import game.entities.Block;
import game.entities.Dispenser;
import game.entities.Entity;
import game.entities.Ingredient;
import game.entities.Player;
import game.entities.Reciever;
import game.entities.Wall;
import game.entities.appliances.Appliance;
import game.entities.appliances.Modulator;
import game.entities.appliances.Multiplicator;
import game.entities.appliances.Powerer;
import game.entities.appliances.Subtractor;

public class World {
	public static final int T = 64, tileW = 14, tileH = 10;
	public static final int worldW = tileW*T, worldH = tileH*T;

	public static ArrayList<Entity> entities = new ArrayList<Entity>();
	public static ArrayList<Block> blocks = new ArrayList<Block>();
	public static ArrayList<Appliance> appliances = new ArrayList<Appliance>();
	public static ArrayList<Ingredient> grabables = new ArrayList<Ingredient>();
	public static ArrayList<Dispenser> dispensers = new ArrayList<Dispenser>();
	public static ArrayList<Wall> walls = new ArrayList<Wall>();

	public static Color floorColor = new Color(0,0,0);

	public static Camera cam;
	public static Player player;
	public static Reciever reciever;
	
	public World() {
		createWallBorder(0,0,tileW,tileH);
		cam = new Camera(Game.screenW,Game.screenH);
		player = new Player(worldW/2,worldH/2);

		addEntity(new Subtractor(2*T,1*T));
		addEntity(new Subtractor(7*T/2,1*T));

		addEntity(new Dispenser(1*T,4*T,"q"));
		addEntity(new Dispenser(1*T,6*T,"p"));
		

		addEntity(new Multiplicator(2*T,15*T/2));
		addEntity(new Multiplicator(4*T,15*T/2));

		addEntity(new Modulator(17*T/2,15*T/2));
		addEntity(new Modulator(21*T/2,15*T/2));

		addEntity(new Dispenser(24*T/2,7*T/2,"e"));
		addEntity(new Dispenser(24*T/2,10*T/2,"M"));
		
		addEntity(new Powerer(19*T/2,1*T));
		addEntity(new Powerer(11*T,1*T));
		
		reciever = new Reciever(6*T,T);
		addEntity(reciever);
	}
	
	public static boolean isColidingBox(Rectangle r1) {
		for (Block other : blocks) {
			if (other.intersects(r1)) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean isColidingBox(int x, int y, int w, int h) {
		Rectangle r1 = new Rectangle(x,y,w,h);
		
		for (Block other : blocks) {
			if (other.intersects(r1)) {
				return true;
			}
		}
		return false;
	}

	public static <T extends Entity> T getColidingEntityOnList(int x, int y, int w, int h, ArrayList<T> list) {
		Rectangle r1 = new Rectangle(x,y,w,h);
		
		for (T instance : list) {
			if (instance.getColision().intersects(r1)) {
				return instance;
			}
		}
		return null;
	}
	
	public static <T extends Entity> T getColidingEntityOnList(int x, int y, int w, int h, T val, ArrayList<T> list) {
		Rectangle r1 = new Rectangle(x,y,w,h);
		
		for (T instance : list) {
			if (instance.getColision().intersects(r1) && instance != val) {
				return instance;
			}
		}
		return null;
	}
	
	public static <T extends Entity> T getColidingEntityOnList(Rectangle rect, ArrayList<T> list) {
		for (T instance : list) {
			if (instance.getColision().intersects(rect)) {
				return instance;
			}
		}
		return null;
	}
	
	public static void addEntity(Entity e) {
		entities.add(e);
		
		if (e instanceof Ingredient) {
			grabables.add((Ingredient)e);
			
		} else if (e instanceof Appliance) {
			appliances.add((Appliance)e);
		} else if (e instanceof Dispenser) {
			dispensers.add((Dispenser)e);
		}
		
	}
	
	public void createWall(int startXTile, int startYTile, int widthInTiles, int heightInTiles) {
		for (int xx = 0; xx < widthInTiles; xx++) {
			for (int yy = 0; yy < heightInTiles; yy++) {
				walls.add(new Wall((startXTile+xx)*World.T, (startYTile+yy)*World.T));
			}
		}
		
		for (Wall w : walls) {
			w.checkIfBottom();
		}
		
	}
	
	public void createWallBorder(int startXTile, int startYTile, int widthInTiles, int heightInTiles) {
		for (int xx = 0; xx < widthInTiles; xx++) {
			for (int yy = 0; yy < heightInTiles; yy++) {
				if (xx == 0 || yy == 0 || xx == widthInTiles-1 || yy == heightInTiles-1) {
					walls.add(new Wall((startXTile+xx)*World.T, (startYTile+yy)*World.T));
				}
			}
		}
		
		for (Wall w : walls) {
			w.checkIfBottom();
		}
		
	}
	
	public void addWall(Wall e) {
		walls.add(e);
		
		for (Wall w : walls) {
			w.checkIfBottom();
		}
	}
	
	public static void removeEntity(Entity e) {
		if (entities.contains(e)) {
			entities.remove(e);
		}
		
		if (grabables.contains(e)) {
			grabables.remove((Ingredient)e);
		} else if (appliances.contains(e)) {
			appliances.remove((Appliance)e);
		} else if (e instanceof Dispenser) {
			dispensers.remove((Dispenser)e);
		}
		
	}
	
	public void tick() {
		player.update();
		
		for (Entity e : entities) {
			e.update();
		}
		
		cam.moveCamera();
	}
	
	public void render(Graphics g) {
		
		g.setColor(Color.red);

//		for (Block b : blocks) {
//			Camera.drawRectInCamera(b.x, b.y, b.width, b.height, g);
//		}
		
		for (Wall w : walls) {
			w.render(g);
		}
		
		for (Entity e : entities) {
			e.render(g);
		}
		
		player.render(g);
		
	}

}
