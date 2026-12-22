// Chicken.java
// Created by: N. Kirillov
// Jan 20 2025
// Creating the playable character
package hellofx;

import java.util.List;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Chicken extends Shape{

    //initilizing variables
    private double dy = -10;
    private double dx = 10;
    private double logDx;
    private List<Log> logs;
    List<Rectangle> rivers;
    int i = 0;
    int start = 0;
    int steps = 0;
    boolean click;
    boolean riverCollide;
    boolean logCollide;
    String direction;
    AnimationTimer timer;
    Score file = new Score();
    Image cskin1 = new Image(getClass().getResourceAsStream("Chicken.png"));
    Image cskin2 = new Image(getClass().getResourceAsStream("FestiveChicken.png"));
    Image cskin3 = new Image(getClass().getResourceAsStream("RoyalChicken.png"));

    //constructor for the chicken class
    public Chicken(double width, double height, List<Log> logs, List<Rectangle> rivers) 
    {
        rect = new Rectangle(width, height);
        rect.setX(360);
        rect.setY(815);

        //setting the chicken skin
        switch(file.getSkin())
        {
            case 1:
                rect.setFill(new ImagePattern(cskin1));
                break;
            case 2:
                rect.setFill(new ImagePattern(cskin2));
                break;
            case 3:
                rect.setFill(new ImagePattern(cskin3));
                break;
        }

        //setting the arraylists to check for collisions
        this.logs = logs;
        this.rivers = rivers;

        //making the chicken move down the screen
        constantMove();
    }

    //the animation method for how the chicken moves through human input
    public void move()
    {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double y = rect.getY();
                double x = rect.getX();

                //checking if the chicken has collided to stop it forever
                if (collide)
                {
                    timer.stop();
                }
                else
                {
                    // Move the Chicken any direction
                    if(!(i<9))
                    {
                        stop();
                        i=0; 
                    }
                    else
                    {
                        start=1;
                        switch(direction)
                        {
                            case "UP":
                                rect.setY(y + dy);
                                i++;
                                steps++;
                                break;
                            case "DOWN":
                                rect.setY(y - dy);
                                i++;
                                steps--;
                                break;
                            case "LEFT":
                                rect.setX(x - dx);
                                i++;
                                break;
                            case "RIGHT":
                                rect.setX(x + dx);
                                i++;
                                break;
                        }
                    }
                }
            }
        };
        timer.start(); 
    }

    //animation method to constantly make the chicken move down the screen
    public void constantMove()
    {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double y = rect.getY();
                double x = rect.getX();

                //checking if the chicken has collided to stop it forever
                if(!collide)
                {
                    //checking the screen boundry collisions
                    if (y >= 910 || x<=-90 ||x>=900)
                    {
                        collide = true;
                        result(rect, (int)(steps/9));
                        timer.stop();
                    }
                    else if(start==1) //checking if an input has been made before moving
                    {
                        rect.setY(y+0.5);
                        logCollide = true;
                        riverCollide = true;

                        //checking for log and river collisions
                        for (Log log : logs)
                        {
                            if(rect.getBoundsInParent().intersects(log.getRect().getBoundsInParent()))
                            {
                                logCollide = false;
                                logDx = log.getDx();
                                break;
                            }
                        }

                        for (Rectangle rec : rivers)
                        {
                            if(rect.getBoundsInParent().intersects(rec.getBoundsInParent()))
                            {
                                riverCollide = false;
                                break;
                            }
                        }

                        //deciding if the chicken is in the river or on a log
                        if(!riverCollide && logCollide)
                        {
                            collide = true;
                            result(rect,(int)(steps/9));
                            timer.stop();
                        }
                        else if(!logCollide)
                        {
                            rect.setX(x+logDx);
                        }
                    }
                }
                else if((int) (steps/9)>file.getHighScore()) //cheching if they accomplished a new high score
                {
                    file.setHighScore((int)(steps/9));
                }
        }
        };
        timer.start(); 
    }

    //method to set the collide value
    public void setCollide(boolean a)
    {
        collide = a;
    }

    //method to set a click value
    public void setClick(boolean a)
    {
        click = a;
    }

    //method to set a move value
    public void setMove(String a)
    {
        direction = a;
    } 

    //method to get start value
    public int getStart()
    {
        return start; 
    } 

    //method to get score value
    public int getScore()
    {
        return (int)(steps/9); 
    } 
}
