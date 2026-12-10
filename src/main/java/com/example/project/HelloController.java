package com.example.project;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {

    @FXML
    private TextField fileTextField;

    @FXML
    private ListView<haj> hajListView;

    @FXML
    private Label betoltLabel;

    @FXML
    private ComboBox<String> keresesComboBox;

    @FXML
    private TextField nevTextField;

    private ArrayList<haj> hajArrayList = new ArrayList<>();

    @FXML
    private void betoltes() {

        Scanner scanner = null;
        String fbe = fileTextField.getText();

        if (fbe != null && !fbe.isEmpty()) {
            try {
                scanner = new Scanner(HelloApplication.class.getResourceAsStream("/" + fbe));
                hajArrayList.clear();
                while (scanner.hasNext()) {
                    String[] data = scanner.nextLine().split(";");
                    hajArrayList.add(
                            new haj(data[0], data[1], data[2], Integer.parseInt(data[3]))
                    );
                }
                hajListView.getItems().clear();
                hajListView.getItems().addAll(hajArrayList);

                betoltLabel.setText("Betöltve: " + hajArrayList.size());
            } catch (Exception e) {
                betoltLabel.setText("Nem sikerült betölteni!");
            } finally {
                if (scanner != null) scanner.close();
            }
        }
    }

    @FXML
    public void initialize() {
        keresesComboBox.getItems().addAll(
                "Kopasz",
                "átlagos hajszál",
                "átlagfeletti"
        );
    }

    @FXML
    private void kereses() {
        String valasztott = keresesComboBox.getValue();
        String nev = nevTextField.getText();

        hajListView.getItems().clear();


        for (haj h : hajArrayList) {
            boolean kategoriaJo = false;
            if (valasztott == null) {
                kategoriaJo = true;
            }else if (valasztott.equals("Kopasz") && h.hajszalak < 1000) {
                kategoriaJo = true;
            } else if (valasztott.equals("átlagos hajszál") && h.hajszalak >= 1000 && h.hajszalak <= 150000) {
                kategoriaJo = true;
            } else if (valasztott.equals("átlagfeletti") && h.hajszalak > 150000) {
                kategoriaJo = true;
            }

            boolean nevJo = nev == null || nev.isEmpty() || h.nev.toLowerCase().contains(nev.toLowerCase());
            if (kategoriaJo && nevJo){
                hajListView.getItems().add(h);
            }
        }
        betoltLabel.setText("Találatok száma: " + hajListView.getItems().size());
    }

    @FXML
    private void alaphelyzet() {
        keresesComboBox.getSelectionModel().clearSelection();
        nevTextField.clear();
        hajListView.getItems().clear();
        hajListView.getItems().addAll(hajArrayList);
        betoltLabel.setText("Betöltve: " + hajListView.getItems().size());
    }
}