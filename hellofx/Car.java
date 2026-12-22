// Car.java
// Created by: N. Kirillov
// Jan 20 2025
// creating the car obstacle of crossy road
package hellofx;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Car extends Shape{
    //initilizes the variables
    private double dx;
    private double dy = 0.5;
    private double xcore = Math.random()*720;
    AnimationTimer timer;
    private Image small = new Image(getClass().getResourceAsStream("smallCar.png"));
    private Image med = new Image(getClass().getResourceAsStream("mediumCar.png"));
    private Image big = new Image(getClass().getResourceAsStream("bigCar.png"));
    Chicken player;

    //constructor to make the car
    public Car(double ycore, Chicken player)
    {
        //creates the viewable car
        rect = new Rectangle((int)(Math.random()*3 + 1)*90, 80);
        rect.setX(xcore);
        rect.setY(ycore+5);

        //deciding which car to use
        switch((int)rect.getWidth())
        {
            case 90:
                rect.setFill(new ImagePattern(small));
                break;
            case 180:
                rect.setFill(new ImagePattern(med));
                break;
            case 270:
                rect.setFill(new ImagePattern(big));
                break;
        }

        //deciding the direction of the car
        if (Math.random()*1-0.5>=0)
        {
            dx = Math.random()*5 + 1;
        }
        else
        {
            dx = -Math.random()*5 - 1;
            rect.setScaleX(-1);
        }
        this.player = player;
        
        //makes the cars move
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
                if (x < 0-rect.getWidth()) {
                    x = 900;
                    rect.setX(x);
                }

                if (x>900)
                {
                    x = 0-rect.getWidth();
                    rect.setX(x);
                }

                // Move the car and check collisions with the chicken
                rect.setX(x + dx);
                collision();

                //checks if the car collided with the chicken and stops the car
                if (getCollide())
                {
                    timer.stop();
                }
                else 
                {
                    //moving the car from the bottom to the top to make the game infinite
                    if (y>=910)
                    {
                        y = -360-rect.getHeight();
                        rect.setY(y);
                    }

                    //checking if the game has started
                    if(player.getStart()==1)
                    {
                        rect.setY(y+dy);
                    }
                }

                //stopping the cars from moving down if the game is over
                if (player.getCollide())
                {
                    dy = 0;
                }
            }
        };
        timer.start(); 
    }

    //method to check if the car collided with the chicken
    public void collision()
    {
        if(rect.getBoundsInParent().intersects(player.getRect().getBoundsInParent()))
        {
            collide = true;
            result(player.getRect(), player.getScore());
            player.setCollide(collide);
        }
    }
}
