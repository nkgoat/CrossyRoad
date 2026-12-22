// CrossyRoad.java
// Created by: N. Kirillov
// Jan 20 2025
// The main File for the Crossy road game where the button interactions are
package hellofx;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.value.ChangeListener;

import javafx.application.Application; 
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class CrossyRoad extends Application{

    Image logo = new Image("https://assets.stickpng.com/thumbs/580b57fcd9996e24bc43c2ae.png");

    
    //making arraylists for the roads, cars, rivers and logs
    ArrayList<Rectangle> roads = new ArrayList<Rectangle>();
    ArrayList<Rectangle> rivers = new ArrayList<Rectangle>();
    ArrayList<Rectangle> cars = new ArrayList<Rectangle>();
    List<Log> logs = new ArrayList<>();

    //initilizing the stage for the pop up for the instructions
    Stage pop = new Stage();
    Group rootpop = new Group();
    Scene popscene = new Scene(rootpop, 290, 100);

    //initilizing the stage for the pop up for the skins
    Stage popSkin = new Stage();
    Group rootpopSkin = new Group();
    Scene popsceneSkin = new Scene(rootpopSkin, 250, 100);

    //initilizing the group and scene for the game
    Group root = new Group();
    Scene scene = new Scene(root);

    //variables for the chicken and its skins
    Image cskin1 = new Image(getClass().getResourceAsStream("Chicken.png"));
    Image cskin2 = new Image(getClass().getResourceAsStream("FestiveChicken.png"));
    Image cskin3 = new Image(getClass().getResourceAsStream("RoyalChicken.png"));
    Score file = new Score();

    //the starting method for the GUI
    @Override
    public void start(Stage primaryStage) {

        //seting the background color
        scene.setFill(Color.GREEN);

        //creating the chicken/player and adding it to the group
        Chicken player = new Chicken(90,80, logs, rivers);

        //Making the roads and checking if they overlap
        int i = 0;
        int temp = 0;
        while(i<12){
            if(Math.random()<0.5)
            {
                MyRec rod = new MyRec(900, 90, player); 
                for (int j = 0; j<roads.size();j++)
                {
                    if (roads.get(j).getY() == rod.getY())
                    {
                        temp = 1;
                        break;
                    }
                }

                if(temp==0)
                {
                    Car car = new Car(rod.getY(), player);
                    cars.add(car.getRect());
                    roads.add(rod);
                    i++;
                }
                else 
                {
                    temp=0;
                }
            }
            else
            {
                River rect = new River(900,90,player);
                for (int j = 0; j<roads.size();j++)
                {
                    if (roads.get(j).getY() == rect.getY())
                    {
                        temp = 1;
                        break;
                    }
                }

                if(temp==0)
                {
                    Log log = new Log(rect.getY(), player,0,0);
                    Log log1 = new Log(rect.getY(), player,log.getRect().getX() + (int)(Math.random()*3+1)*90 + log.getRect().getWidth(),log.getDx());
                    cars.add(log.getRect());
                    cars.add(log1.getRect());
                    logs.add(log);
                    logs.add(log1);
                    rivers.add(rect);
                    roads.add(rect);
                    i++;
                }
                else 
                {
                    temp=0;
                }
            }
        }

        //adding everything to the group
        root.getChildren().addAll(roads);
        root.getChildren().addAll(cars);
        root.getChildren().add(player.getRect());

        //adding the mouse interaction
        click(scene, player);

        //creating the play again button with its function and adding it to the group
        Button butt = new Button("Play Again!");
        restart(butt, primaryStage);
        root.getChildren().add(butt);

        //creating the skins button with its function and adding it to the group
        Button skin = new Button("Skins");
        skin.setLayoutX(0);
        skin.setLayoutY(880);
        Skins(skin, player);
        root.getChildren().add(skin);
        

        //creating the instructions button to say the mechanics of the game
        Button buttHelp = new Button("Instructions");
        buttHelp.setLayoutX(810);
        buttHelp.setLayoutY(0);
        Instructions(buttHelp);
        root.getChildren().add(buttHelp);

        //creating the text that says the highscore at the bottom of the screen
        Text highscore = new Text("" + file.getHighScore());
        highscore.setX(820);
        highscore.setY(900);
        highscore.setFill(Color.WHITE);
        highscore.setFont(new Font(40));
        root.getChildren().add(highscore);

        //setting the stage up and adding everything
        primaryStage.setWidth(900);
        primaryStage.setHeight(940);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Crossy Road");
        primaryStage.getIcons().add(logo);
        primaryStage.show();
    }

    //main method
    public static void main(String[] args) {
        launch(args);
    }

    //adding the mouse click interaction between the chicken
    private void click(Scene scene, Chicken player)
    {
        scene.setOnKeyPressed(event -> {
            String keyText = event.getText();
            switch(keyText)
            {
                case "w":
                    player.setMove("UP");
                    player.move();
                    break;
                case "a":
                    player.setMove("LEFT");
                    player.move();
                    break;
                case "s":
                    player.setMove("DOWN");
                    player.move();
                    break;
                case "d":
                    player.setMove("RIGHT");
                    player.move();
                    break;
            }
            keyText = null; //reset the keyText
        }); 
    }

    //adding the interaction component of the restart button
    private void restart(Button butt, Stage primaryStage)
    {
        butt.setOnMouseClicked( e ->
        {
            primaryStage.close();
            Platform.runLater( () -> new CrossyRoad().start( new Stage() ) );
        } );
        primaryStage.setScene( new Scene( new StackPane( butt ) ) ); 
    }

    //adding the instruction information
    private void Instructions(Button buttHelp)
    {
        buttHelp.setOnMouseClicked( e ->
        {
            rootpop.getChildren().add(new Text(5,40,"Your Goal is to not crash or disappear from view!!!\nTo move around you must press the \nWASD keys and avoid the moving cars and the rivers.\nTo get over rivers use the logs."));
            pop.setScene(popscene);
            pop.setTitle("Instructions");
            pop.show();
        } );
    }

    //adding the skins button and the interaction with the chicken
    private void Skins(Button skin, Chicken player)
    {
        skin.setOnMouseClicked( e ->
        {
            ToggleGroup group = new ToggleGroup();
            RadioButton skin1 = new RadioButton("Default");
            skin1.setToggleGroup(group);
            RadioButton skin2 = new RadioButton("Festive");
            skin2.setLayoutY(20);
            skin2.setToggleGroup(group);
            RadioButton skin3 = new RadioButton("King");
            skin3.setLayoutY(40);
            skin3.setToggleGroup(group);
            switch (file.getSkin()) 
            {
                case 1:
                    skin1.setSelected(true);
                    break;
                case 2:
                    skin2.setSelected(true);
                    break;
                case 3:
                    skin3.setSelected(true);
                    break;
            }
            group.selectedToggleProperty().addListener(new ChangeListener<Toggle>()  
            { 
                public void changed(ObservableValue<? extends Toggle> ob, Toggle o, Toggle n) 
                { 
    
                    RadioButton rb = (RadioButton)group.getSelectedToggle(); 
    
                    if (rb != null) { 
                        String s = rb.getText(); 
    
                        switch(s)
                        {
                            case "Default":
                                player.getRect().setFill(new ImagePattern(cskin1));
                                file.setSkin(1);
                                break;
                            case "Festive":
                                player.getRect().setFill(new ImagePattern(cskin2));
                                file.setSkin(2);
                                break;
                            case "King":
                                player.getRect().setFill(new ImagePattern(cskin3));
                                file.setSkin(3);
                                break;
                        }
                    } 
                } 
            });

            //adding the radio buttons to the pop out stage
            rootpopSkin.getChildren().addAll(skin1, skin2, skin3);
            popSkin.setScene(popsceneSkin);
            popSkin.setTitle("Skins");
            popSkin.show();
        } );
    }
}
