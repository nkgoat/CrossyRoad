// Score.java
// Created by: N. Kirillov
// Jan 20 2025
// creating a class that reads the highscore and skins that were last used/achieved
package hellofx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Score {

    //initilizing variables
    int highScore;
    int skin;

    //constructor that gets the highscore and skin from the file
    public Score() {
        try (BufferedReader reader = new BufferedReader(new FileReader("HighScore.txt"))){
        highScore = Integer.parseInt(reader.readLine());
        skin = Integer.parseInt(reader.readLine());
        } catch (IOException | NumberFormatException e)
        {
            highScore = 0;
            skin = 1;
        }
    }

    //method to get highscore
    public int getHighScore() {
        return highScore;
    }

    //method to get Skin
    public int getSkin() {
        return skin;
    }

    //method to set highscore
    public void setHighScore(int highScore)  {
        this.highScore = highScore;
        update();
    }

    //method to set Skin
    public void setSkin(int skin)  {
        this.skin = skin;
        update();
    }

    //method to update the file
    private void update() 
    {
        try(FileWriter writer = new FileWriter("HighScore.txt",false)){
        writer.write(highScore + "\n" + skin);
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
