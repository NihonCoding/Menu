package menu;

import java.util.Random;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

public class ShadesOfGreen {
	private int curColorIndex = 0;
	private final Random random = new Random(50);

	//Create color table
	private final Color [] colorTable = {
	        Color.rgb(0, 50, 0),
	        Color.rgb(0, 75, 0),
            Color.rgb(0, 100, 0),
            Color.rgb(0, 125, 0),
            Color.rgb(0, 150, 0),
            Color.rgb(0, 175, 0),
            Color.rgb(0, 200, 0),
            Color.rgb(0, 225, 0),
            Color.rgb(0, 250, 0),	
	};
    
	//Create string for readability
    private String colorToString(Color color) {
        int r = (int)Math.round(color.getRed() * 255.0);
        int g = (int)Math.round(color.getGreen() * 255.0);
        int b = (int)Math.round(color.getBlue() * 255.0);
        int o = (int)Math.round(color.getOpacity() * 255.0);

        return String.format("%02x%02x%02x%02x" , r, g, b, o);
    }
    
    //Create to loop through color array
    Color generateRandomShadeOfGreen() {
        int nextColorIndex = curColorIndex;

        while (nextColorIndex == curColorIndex) {
            nextColorIndex = random.nextInt(colorTable.length);
        }

        curColorIndex = nextColorIndex;

        return colorTable[nextColorIndex];
    }	
}
