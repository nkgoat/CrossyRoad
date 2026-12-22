// MyRec.java
// Created by: N. Kirillov
// Jan 20 2025
// creating the roads where the cars travel
package hellofx;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class MyRec extends Rectangle{
    
    //initilizes the variables
    Image image = new Image("https://media.istockphoto.com/id/1042084638/photo/asphalt-texture-background.jpg?s=612x612&w=0&k=20&c=2pv8igIyvV2O_OE4jzr2CanEJmQsjum8stE_oIo5RS0=");
    Chicken player;
    AnimationTimer timer;

    //constructor to make the roads for the cars
    public MyRec(double width, double height, Chicken player) {
		super(width, height);
        this.player = player;
        int rand = (int)(Math.random()*13)*90 - 360;
		setY(rand);
        setX(0); 
		setFill(new ImagePattern(image));
        move();
	}

    //method to make the roads move
    public void move()
    {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double y = getY();

                // Move the road move down
                if(player.getStart()==1)
                {
                    setY(y+0.5);
                }

                //checking if they reached the bottom and reseting them
                if (y>=900)
                {
                    y = -360-getHeight();
                    setY(y);
                }

                //checks if the chicken collided
                if (player.getCollide())
                {
                    timer.stop();
                }
            }
        };
        timer.start(); 
    }
}
