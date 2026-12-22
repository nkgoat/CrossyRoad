// River.java
// Created by: N. Kirillov
// Jan 20 2025
// creating the river as an object with collisions
package hellofx;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class River extends Rectangle{

    //initilizng variables
    Chicken player;
    AnimationTimer timer;
    double dy = 0.5;
    Image water = new Image(getClass().getResourceAsStream("water.jpg"));

    //constructor to make the rivers
    public River(double width, double height, Chicken player) {
		super(width, height);
        this.player = player;
        int rand = (int)(Math.random()*13)*90 - 360;
		setY(rand);
        setX(0); 
        setFill(new ImagePattern(water));      
        move();
	}

    //method to make the rivers move down 
    public void move()
    {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double y = getY();

                //checking if the river reached the bottom and reseting it
                if (y>=900)
                {
                    y = -360-getHeight();
                    setY(y);
                }

                //checking gzme status
                if (!player.getCollide())
                {
                    // Move the river down when game starts
                    if(player.getStart()==1)
                    {
                        setY(y+dy);
                    }
                }
                else
                {
                    timer.stop();
                }
            }
        };
        timer.start(); 
    }
}
