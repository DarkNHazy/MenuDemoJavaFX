/*
 * Copyright (C) 2026 DarkNHazy <darknhazy74@gmail.com>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.boor;

import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author DarkNHazy <darknhazy74@gmail.com>
 */
public class Main extends Application {

    private Stage primaryStage;
    private BorderPane mainLayout;
    private static final int DEFAULT_WIDTH = 600;
    private static final int DEFAULT_HEIGHT = 600;
    private static final String BLUE_DIE = "Blue";
    private static final String GREEN_DIE = "Green";
    private static final String RED_DIE = "Red";

    String defaultColor;

    /**
     * Stock Ticker Die Declarations
     */
    Label stockLabel = new Label();
    Label actionLabel = new Label();
    Label eventLabel = new Label();

    /**
     * Standard Dice Declarations
     *
     * We will assume that this is a standard dice set for a game of Yahtzee.
     * There are 5 - D6 dice in a game of Yahtzee.
     */
    Label yD01Label = new Label();
    Label yD02Label = new Label();
    Label yD03Label = new Label();
    Label yD04Label = new Label();
    Label yD05Label = new Label();

    /**
     * D-20 Die Declarations
     *
     */
    Label d20Label = new Label();

    private ImageView tmpImageView;
    private Image tmpImage;

    @Override
    public void start(Stage stage) throws Exception {
        defaultColor = GREEN_DIE;
        primaryStage = stage;
        primaryStage.setTitle("Menu Demo with JavaFX");
        mainLayout = new BorderPane();
        Scene myScene = new Scene(mainLayout, DEFAULT_WIDTH, DEFAULT_HEIGHT);
        primaryStage.getIcons().add(new Image("com/boor/resources/menuIcon.png"));

        /**
         * Menu Bar Setup
         */
        MenuBar menuBar = new MenuBar();

        // Create the File Menu
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        fileMenu.getItems().addAll(new SeparatorMenuItem(), exitItem);

        // Create Options Menu
        Menu optionsMenu = new Menu("Options");
        RadioMenuItem dieTypeOne = new RadioMenuItem("Stock Ticker Dice");
        RadioMenuItem dieTypeTwo = new RadioMenuItem("Standard Dice");
        RadioMenuItem dieTypeThree = new RadioMenuItem("D-20 Die");
        ToggleGroup dieGroup = new ToggleGroup();
        dieTypeOne.setToggleGroup(dieGroup);
        dieTypeTwo.setToggleGroup(dieGroup);
        dieTypeThree.setToggleGroup(dieGroup);
        dieTypeOne.setSelected(true);

        RadioMenuItem colorRed = new RadioMenuItem("Red");
        RadioMenuItem colorGreen = new RadioMenuItem("Green");
        RadioMenuItem colorBlue = new RadioMenuItem("Blue");
        ToggleGroup colorGroup = new ToggleGroup();
        colorRed.setToggleGroup(colorGroup);
        colorGreen.setToggleGroup(colorGroup);
        colorBlue.setToggleGroup(colorGroup);
        colorGreen.setSelected(true);
        colorRed.setDisable(true);
        colorGreen.setDisable(true);
        colorBlue.setDisable(true);
        optionsMenu.getItems().addAll(dieTypeOne, dieTypeTwo, dieTypeThree,
                new SeparatorMenuItem(), colorRed, colorGreen, colorBlue);

        // Create Help Menu
        Menu helpMenu = new Menu("_Help");
        MenuItem aboutItem = new MenuItem("_About");
        aboutItem.setAccelerator(KeyCombination.keyCombination("shortcut+A"));
        helpMenu.getItems().add(aboutItem);
        menuBar.getMenus().addAll(fileMenu, optionsMenu, helpMenu);

        /**
         * Create body of App
         */
        stockLabel = ImgService.loadImage("com/boor/resources/dieStock1.png");
        actionLabel = ImgService.loadImage("com/boor/resources/dieAction1.png");
        eventLabel = ImgService.loadImage("com/boor/resources/dieEvent1.png");

        yD01Label = ImgService.loadImage("com/boor/resources/die"
                + defaultColor + "1.png");
        yD02Label = ImgService.loadImage("com/boor/resources/die"
                + defaultColor + "1.png");
        yD03Label = ImgService.loadImage("com/boor/resources/die"
                + defaultColor + "1.png");
        yD04Label = ImgService.loadImage("com/boor/resources/die"
                + defaultColor + "1.png");
        yD05Label = ImgService.loadImage("com/boor/resources/die"
                + defaultColor + "1.png");
        d20Label = ImgService.loadImage("com/boor/resources/D20"
                + defaultColor + "L20.png");

        HBox stockTickerPanel = new HBox(3);
        stockTickerPanel.setAlignment(Pos.CENTER);
        stockTickerPanel.setSpacing(100);
        stockTickerPanel.getChildren().addAll(stockLabel, actionLabel, eventLabel);
        HBox yahtzePanel = new HBox(5);
        yahtzePanel.setAlignment(Pos.CENTER);
        yahtzePanel.setSpacing(50);
        yahtzePanel.getChildren().addAll(yD01Label, yD02Label, yD03Label, yD04Label, yD05Label);
        HBox d20Panel = new HBox(1);
        d20Panel.setAlignment(Pos.CENTER);
        d20Panel.getChildren().add(d20Label);
        VBox centerPanel = new VBox(3);
        centerPanel.getChildren().addAll(stockTickerPanel, yahtzePanel, d20Panel);

        /**
         * Die roll
         */
        Random rand = new Random();
        Button rollButton = new Button("Roll");

        rollButton.setOnAction((ActionEvent e) -> {
            // disable button to prevent repeated clicking
            rollButton.setDisable(true);
            // roll for 3 seconds
            long startTime = System.currentTimeMillis();
            Platform.runLater(() -> {

                new AnimationTimer() {
                    long startTime = -1;
                    long durationNanos = 3_000_000_000L; // 3 seconds
                    
                    @Override
                    public void handle(long now) {
                        if(startTime < 0) startTime = now;
                        if (now - startTime > durationNanos){
                            this.stop();
                        }
                        if (dieTypeOne.isSelected()) {
                            // roll dice
                            int dieStock = rand.nextInt(1, 7);
                            int dieAction = rand.nextInt(1, 7);
                            int dieEvent = rand.nextInt(1, 7);
                            
                            //update dice images
                            ImgService.updateImage(stockLabel,
                                    "com/boor/resources/dieStock" + dieStock + ".png");
                            ImgService.updateImage(actionLabel,
                                    "com/boor/resources/dieAction" + dieAction + ".png");
                            ImgService.updateImage(eventLabel,
                                    "com/boor/resources/dieEvent" + dieEvent + ".png");
                        } else if (dieTypeTwo.isSelected()) {
                            int dieOne = rand.nextInt(1, 7);
                            int dieTwo = rand.nextInt(1, 7);
                            int dieThree = rand.nextInt(1, 7);
                            int dieFour = rand.nextInt(1, 7);
                            int dieFive = rand.nextInt(1, 7);

                            ImgService.updateImage(yD01Label,
                                    "com/boor/resources/die" + defaultColor + dieOne + ".png");
                            ImgService.updateImage(yD02Label,
                                    "com/boor/resources/die" + defaultColor + dieTwo + ".png");
                            ImgService.updateImage(yD03Label,
                                    "com/boor/resources/die" + defaultColor + dieThree + ".png");
                            ImgService.updateImage(yD04Label,
                                    "com/boor/resources/die" + defaultColor + dieFour + ".png");
                            ImgService.updateImage(yD05Label,
                                    "com/boor/resources/die" + defaultColor + dieFive + ".png");
                        } else if (dieTypeThree.isSelected()) {
                            int dieD20 = rand.nextInt(1, 21);

                            ImgService.updateImage(d20Label,
                                    "com/boor/resources/D20" + defaultColor + "L" + dieD20 + ".png");
                        }

                        // endTime = System.currentTimeMillis();
                    }
                }.start();

                rollButton.setDisable(false);
            });

        });

        /**
         * Event Handlers
         */
        EventHandler<ActionEvent> MEHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent ae) {
                String name = ((MenuItem) ae.getTarget()).getText();

                // If Exit is chosen, this application is terminated.
                switch (name) {
                    case "Exit":
                        Platform.exit();
                        break;
                    case "Stock Ticker Dice":
                        stockTickerPanel.setVisible(true);
                        d20Panel.setVisible(false);
                        yahtzePanel.setVisible(false);
                        colorRed.setDisable(true);
                        colorGreen.setDisable(true);
                        colorBlue.setDisable(true);
                        break;
                    case "Standard Dice":
                        stockTickerPanel.setVisible(false);
                        d20Panel.setVisible(false);
                        yahtzePanel.setVisible(true);
                        colorRed.setDisable(false);
                        colorGreen.setDisable(false);
                        colorBlue.setDisable(false);
                        break;
                    case "D-20 Die":
                        stockTickerPanel.setVisible(false);
                        d20Panel.setVisible(true);
                        yahtzePanel.setVisible(false);
                        colorRed.setDisable(false);
                        colorGreen.setDisable(false);
                        colorBlue.setDisable(false);
                        break;
                    case "Red":
                        setDefaultColor(RED_DIE);
                        ImgService.updateImage(yD01Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD02Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD03Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD04Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD05Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(d20Label, "com/boor/resources/D20" + defaultColor
                                + "L20.png");
                        break;
                    case "Green":
                        setDefaultColor(GREEN_DIE);
                        ImgService.updateImage(yD01Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD02Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD03Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD04Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD05Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(d20Label, "com/boor/resources/D20" + defaultColor
                                + "L20.png");
                        break;
                    case "Blue":
                        setDefaultColor(BLUE_DIE);
                        ImgService.updateImage(yD01Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD02Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD03Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD04Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(yD05Label, "com/boor/resources/die" + defaultColor
                                + "1.png");
                        ImgService.updateImage(d20Label, "com/boor/resources/D20" + defaultColor
                                + "L20.png");
                        break;
                    case "_About":
                        Stage aboutMenu = new Stage();
                        BorderPane aboutLayout = new BorderPane();
                        aboutMenu.initModality(Modality.APPLICATION_MODAL);
                        aboutMenu.initOwner(primaryStage);
                        
                        /**
                         * Setup About Scene
                         */
                        Label title = new Label("Dice Explanations");
                        title.setPrefSize(500,50);
                        title.setAlignment(Pos.CENTER);
                        Scene aboutScene = new Scene(aboutLayout, DEFAULT_WIDTH - 100, DEFAULT_HEIGHT);
                        aboutLayout.setTop(title);
                        
                        aboutMenu.setTitle("JavaFX Die Explanations");
                        aboutMenu.getIcons().add(new Image("com/boor/resources/D20B20.png"));
                        aboutMenu.setScene(aboutScene);
                        aboutMenu.show();
                        break;

                    default:
                        break;
                }
            }
        };

        exitItem.setOnAction(MEHandler);
        dieTypeOne.setOnAction(MEHandler);
        dieTypeTwo.setOnAction(MEHandler);
        dieTypeThree.setOnAction(MEHandler);
        colorRed.setOnAction(MEHandler);
        colorGreen.setOnAction(MEHandler);
        colorBlue.setOnAction(MEHandler);
        aboutItem.setOnAction(MEHandler);

        d20Panel.setVisible(false);
        yahtzePanel.setVisible(false);
        stockTickerPanel.setVisible(true);
        rollButton.setStyle("-fx-background-radius: 5px;");
        rollButton.setPrefSize(600, 50);

        mainLayout.setTop(menuBar);
        mainLayout.setCenter(centerPanel);
        mainLayout.setBottom(rollButton);
        primaryStage.setScene(myScene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    private void setDefaultColor(String color) {
        defaultColor = color;
    }

}
