package game.core;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Keys implements KeyListener {
	
	public static boolean UpKey = false,LeftKey = false,DownKey = false,RightKey = false;
	
	public static boolean ZKey, XKey;
	
	@Override
	public void keyPressed(KeyEvent e) {
		switch(e.getKeyCode()) {
			case KeyEvent.VK_UP:
				UpKey = true;
				break;
			case KeyEvent.VK_LEFT:
				LeftKey = true;
				break;
			case KeyEvent.VK_DOWN:
				DownKey = true;
				break;
			case KeyEvent.VK_RIGHT:
				RightKey = true;
				break;
			case KeyEvent.VK_Z:
				ZKey = true;
				break;
			case KeyEvent.VK_X:
				XKey = true;
				break;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		switch(e.getKeyCode()) {
			case KeyEvent.VK_UP:
				UpKey = false;
				break;
			case KeyEvent.VK_LEFT:
				LeftKey = false;
				break;
			case KeyEvent.VK_DOWN:
				DownKey = false;
				break;
			case KeyEvent.VK_RIGHT:
				RightKey = false;
				break;
			case KeyEvent.VK_Z:
				ZKey = false;
				break;
			case KeyEvent.VK_X:
				XKey = false;
				break;
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {   }
}
