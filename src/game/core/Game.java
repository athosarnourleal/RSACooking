package game.core;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

import game.entities.Ingredient;

public class Game extends Canvas implements Runnable,MouseListener,MouseMotionListener {
	
	private static final long serialVersionUID = 1L;
	public static final double SCALE = 1;
	public static final int screenW = World.worldW, screenH = World.worldH;
	public static final int FPS = 60;

	private JFrame frame;
	private final String title = "RSA Cooking";
	private BufferedImage screen = new BufferedImage(screenW,screenH,BufferedImage.TYPE_4BYTE_ABGR_PRE);

	public Font textFont = new Font(Font.MONOSPACED, Font.PLAIN, 30);
	
	public Thread thread = new Thread(this);
	public static boolean isRunning = false;
	
	private static int mousex = 0, mousey = 0;
	
	public static Menu mainMenu;
	public static Keys keys;
	public static World world;
	public static SpriteSheet sheet;
	
	private static GameState STATE;
	
	
	public Game() {
		this.setPreferredSize(new Dimension(screenW,screenH));
		this.addMouseListener(this);
		this.addMouseMotionListener(this);

		STATE = GameState.GAME;
		
		sheet = new SpriteSheet("res/spritesheet.png");
		
		Ingredient.loadSprites();
		
		keys = new Keys();
		this.addKeyListener(keys);
		
		world = new World();

		initFrame();
		thread.start();
	}
	
	public void initFrame() {
		frame = new JFrame(title);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);
		frame.pack();
		frame.setVisible(true);
		frame.setResizable(true);
		frame.setLocationRelativeTo(null);
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // iniciar maximizado
		frame.setMinimumSize(this.getPreferredSize());
		requestFocus();
	}
	
	public static double lerp(double start, double end, double factor) {
		return start + (end - start) * factor;
	}
	
	public static double lerp_t(double start, double end, double factor, double tolerance) {
		double delta = (end - start) * factor;
		return (Math.abs(delta) <= tolerance) ? end : start + delta;
	}
	
	
	public static int boolToInt(boolean b) {
		return (b == true) ? 1 : 0;
	}
	
	public void tick() {
		switch(STATE) {
			case MAINMENU:
				
			break;
			case GAME:
				world.tick();
			break;
		}
	}
	
	public void render() {
		BufferStrategy bs = this.getBufferStrategy();
		if (bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = screen.getGraphics();
		g.setFont(textFont);
		
		g.setColor(World.floorColor);
		g.fillRect(0, 0, screenW, screenH);
		// render //

		switch(STATE) {
			case MAINMENU:
				
			break;
			case GAME:
				world.render(g);
			break;
		}
		
		// render //
		g = bs.getDrawGraphics();
		
		Rectangle scr = getBounds();
		g.setColor(Color.black);
		g.fillRect(scr.x,scr.y,scr.width,scr.height);
		g.drawImage(screen, scr.width/2-(int)(screenW*SCALE)/2, scr.height/2-(int)(screenH*SCALE)/2, (int)(screenW*SCALE), (int)(screenH*SCALE), null);

		bs.show();
	}
	
	public static void main(String[] args) {
		new Game();
	}

	public void run() {
		long lastTime = System.nanoTime();
		double ns = 1000000000 / (double)FPS;
		double delta = 0;
		int frames = 0;
		double timer = System.currentTimeMillis();
		isRunning = true;
		
		while (isRunning) {
			long now = System.nanoTime();
			delta += (now-lastTime) / ns;
			lastTime = now;
			if (delta >= 1) {
				tick();
				render();
				
				frames++;
				delta--;
			}
			
			if (System.currentTimeMillis() - timer >= 1000) {
				frame.setTitle(title+" - "+frames);
				frames = 0;
				timer += 1000;
			}
		}
	}
	
	/* MOUSE */

	public void updateMouse(MouseEvent e) {
		Rectangle scr = getBounds();
		int xoff = scr.width/2-World.worldW/2, yoff = scr.height/2-World.worldH/2;
		
		mousex = e.getX()-xoff;
		mousey = e.getY()-yoff;
	}
	
	public static int getMouseX() {
		return mousex;
	}
	
	public static int getMouseY() {
		return mousey;
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mousePressed(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		updateMouse(e);
	}

	@Override
	public void mouseExited(MouseEvent e) {
		updateMouse(e);
	}
	
}