package com.example.prg_fx_lights_hra;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;

public class HelloController {
    private ArrayList<Button> buttons = new ArrayList<Button>();
    private ArrayList<Boolean> buttonsOnOff = new ArrayList<Boolean>();

    @FXML
    private GridPane gridPane;






    public void nastavRandomOnOff(){

    }

//+3+1

    //pokaždé co se spustí program
    public void initialize(){
        //počítá řádky
        for(int row=0; row<3 ;row++){
            //počítá sloupce
            for(int col=0; col<3 ;col++){

                //načte tlačítka
                Button button = new Button();
                button.setPrefSize(180, 180);
                button.setAlignment(Pos.CENTER);

                //přidá tlačítka do polí
                gridPane.add(button,col,row);
                buttons.add(button);

                //nastavý off
                buttonsOnOff.add(false);
                button.setStyle("-fx-base: #204700;");

                //nastaví v kodu místo scenebuilddeeru na jakou metodu bude reagovat
                final int index = (row*3)+col;
                button.setOnAction(e -> {
                    onLightButtonClick(index);
                });

                nastavRandomOnOff();

            }
        }
    }

    public int checkRow(int index){
        int row;
        if(index==0 || index==1 || index==2){
            row = 1;
        }else if (index==3 || index==4 || index==5) {
            row=2;
        }else{
            row=3;
        }
        return row;
    }

    public void flipOnOff(int upravenyIndex){
        boolean onOff = !buttonsOnOff.get(upravenyIndex);
        buttonsOnOff.set(upravenyIndex, onOff);

        if (onOff) {
            buttons.get(upravenyIndex).setStyle("-fx-base: #1aff00;");
        } else {
            buttons.get(upravenyIndex).setStyle("-fx-base: #204700;");
        }
    }

    @FXML
    protected void onLightButtonClick(int index) {
        int currentRow = checkRow(index);
        int requiredRow;

        //uprostřed
        if(buttonsOnOff.get(index).equals(false)) {
            flipOnOff(index);
        }else{
            flipOnOff(index);
        }

        //nalevo
        int indexNalevo = index-1;
        requiredRow = checkRow(indexNalevo);
        if(indexNalevo>=0 && currentRow==requiredRow){
            flipOnOff(indexNalevo);
        }


        //napravo
        int indexNapravo = index+1;
        requiredRow = checkRow(indexNapravo);
        if(indexNapravo<=8 && currentRow==requiredRow){
            flipOnOff(indexNapravo);
        }


        //nahoře - POZOR - index se může měnit
        int indexNahore = index - 3;
        if(indexNahore>=0){
            flipOnOff(indexNahore);
        }


        //dole - POZOR - index se může měnit
        int indexDole = index + 3;
        if(indexDole<=8){
            flipOnOff(indexDole);
        }


    }
}
