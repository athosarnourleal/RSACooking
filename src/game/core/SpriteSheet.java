package game.core;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class SpriteSheet {
	
	private BufferedImage sheet;
	
	public SpriteSheet(String path) {
		
		try {
		    
			sheet = ImageIO.read(new File(path));
		    
		} catch (IOException e) {}
		
	}
	
	public BufferedImage getSprite(int x, int y, int w, int h) {
		return sheet.getSubimage(x, y, w, h);
	}
	
}
