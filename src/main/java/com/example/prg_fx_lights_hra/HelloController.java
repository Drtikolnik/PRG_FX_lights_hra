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

    @FXML
    protected void onLightButtonClick(int index) {
        int currentRow = checkRow(index);
        int requiredRow;

        //uprostřed
        if(buttonsOnOff.get(index).equals(false)) {
            buttons.get(index).setStyle("-fx-base: #1aff00;");
            buttonsOnOff.set(index, true);
        }else{
            buttons.get(index).setStyle("-fx-base: #204700;");
            buttonsOnOff.set(index, false);
        }

        //nalevo
        int indexNalevo = index-1;
        requiredRow = checkRow(indexNalevo);
        if(indexNalevo>=0 && currentRow==requiredRow){
            if(buttonsOnOff.get(indexNalevo).equals(false)) {
                buttons.get(indexNalevo).setStyle("-fx-base: #1aff00;");
                buttonsOnOff.set(indexNalevo, true);
            }else{
                buttons.get(indexNalevo).setStyle("-fx-base: #204700;");
                buttonsOnOff.set(indexNalevo, false);
            }
        }


        //napravo
        int indexNapravo = index+1;
        requiredRow = checkRow(indexNapravo);
        if(indexNapravo<=8 && currentRow==requiredRow){
            if(buttonsOnOff.get(indexNapravo).equals(false)) {
                buttons.get(indexNapravo).setStyle("-fx-base: #1aff00;");
                buttonsOnOff.set(indexNapravo, true);
            }else{
                buttons.get(indexNapravo).setStyle("-fx-base: #204700;");
                buttonsOnOff.set(indexNapravo, false);
            }
        }


        //nahoře - POZOR - index se může měnit
        int indexNahore = index - 3;
        if(indexNahore>=0){
            if(buttonsOnOff.get(indexNahore).equals(false)) {
                buttons.get(indexNahore).setStyle("-fx-base: #1aff00;");
                buttonsOnOff.set(indexNahore, true);
            }else{
                buttons.get(indexNahore).setStyle("-fx-base: #204700;");
                buttonsOnOff.set(indexNahore, false);
            }
        }


        //dole - POZOR - index se může měnit
        int indexDole = index + 3;
        if(indexDole<=8){
            if(buttonsOnOff.get(indexDole).equals(false)) {
                buttons.get(indexDole).setStyle("-fx-base: #1aff00;");
                buttonsOnOff.set(indexDole, true);
            }else{
                buttons.get(indexDole).setStyle("-fx-base: #204700;");
                buttonsOnOff.set(indexDole, false);
            }
        }


    }
}
