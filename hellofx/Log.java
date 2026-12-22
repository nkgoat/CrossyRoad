// log.java
// Created by: N. Kirillov
// Jan 20 2025
// creating the logs to get over the river
package hellofx;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Log extends Shape{

    //initilizing the variables
    private double dx;
    private double dy = 0.5;
    private double xcore = Math.random()*720;
    private Image image = new Image(getClass().getResourceAsStream("log.png"));
    AnimationTimer timer;
    Chicken player;
    
    //constructor to make the log object
    public Log(double ycore, Chicken player, double x, double speed)
    {
        //creates the viewable car
        rect = new Rectangle((int)(Math.random()*3 + 1)*90 + 20, 90);
        rect.setY(ycore);
        rect.setFill(new ImagePattern(image));

        //checking if this is the first or second log on the same river
        if(x==0)
        {
            rect.setX(xcore);
            if (Math.random()*1-0.5>=0)
            {
                dx = Math.random()*5 + 1;
            }
            else
            {
                dx = -Math.random()*5 - 1;
            }
        }
        else 
        {
            rect.setX(x);
            dx = speed;
        }
        this.player = player;
        
        //makes the logs move
        move();
    }

    //method to make the cars move
    public void move()
    {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double x = rect.getX();
                double y = rect.getY();

                // Check for collisions with walls
                if (x < -290) {
                    x = 900;
                    rect.setX(x);
                }

                if (x>900)
                {
                    x = -290;
                    rect.setX(x);
                }

                //checking if it reached the bottom and resseting it
                if (y>=900)
                {
                    y = -360-rect.getHeight();
                    rect.setY(y);
                }

                // Move the log
                rect.setX(x + dx);

                //checks if the chicken has collided
                if (player.getCollide())
                {
                    dy = 0;
                }
                else if(player.getStart()==1)
                {
                    rect.setY(y+dy);
                }
            }
        };
        timer.start(); 
    }

    //method to get the log x speed value
    public double getDx()
    {
        return dx;
    }
}
