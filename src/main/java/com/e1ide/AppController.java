package com.e1ide;

import java.io.IOException;
import java.net.URL;
import java.util.*;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.LineChart;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;

public class AppController implements Initializable {

    @FXML
    private TextField configPath;
    @FXML
    private TextField regCardPath;
    @FXML
    private TextField hooksPath;
    @FXML
    private TextField docPath;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        HashMap<String, String> userProp = MainClass.getUserSettingsMap();
        HashMap<String, String> sysSett = MainClass.getSystemPropertiesMap();

        findRegCardPath();
        findHooksPath();
        findDocumentPath();

        configPath.setText(userProp.get("configPath"));
        regCardPath.setText(userProp.get("regCardPath"));
        hooksPath.setText(userProp.get("hooksPath"));
        docPath.setText(userProp.get("docPath"));

        try {
            readE1ConfigElements();
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
    }

    public void propApplyOnMouseClicked(MouseEvent mouseEvent) {
        HashMap<String, String> userProp = MainClass.getUserSettingsMap();
        HashMap<String, String> sysSett = MainClass.getSystemPropertiesMap();

        findRegCardPath();
        findHooksPath();
        findDocumentPath();

        userProp.put("configPath", configPath.getText());
        userProp.put("regCardPath", regCardPath.getText());
        userProp.put("hooksPath", hooksPath.getText());
        userProp.put("docPath", docPath.getText());

        MainClass.saveProperties();
        MainClass.loadProperties();
    }

    public void readButtonsOnMouseClicked(MouseEvent mouseEvent) throws ParserConfigurationException, IOException, SAXException {
        Flows.findFlows();
        Buttons.findButtons();
    }

    public void findRegCardPath() {
        if (!regCardPath.getText().isEmpty() || configPath.getText().isEmpty()) return;

        regCardPath.setText(configPath.getText().concat("\\Тонкий\\Templates\\Document\\RegCard\\CustomTemplates"));

    }

    public void findHooksPath() {
        if (!hooksPath.getText().isEmpty() || configPath.getText().isEmpty()) return;

        hooksPath.setText(configPath.getText().concat("\\Тонкий\\Templates\\Document\\Hooks\\CustomTemplates"));
    }

    public void findDocumentPath() {
        if (!docPath.getText().isEmpty() || configPath.getText().isEmpty()) return;

        docPath.setText(configPath.getText().concat("\\Тонкий\\Templates\\Document"));
    }

    public static void readE1ConfigElements() throws ParserConfigurationException, IOException, SAXException {
        Flows.findFlows();
        Buttons.findButtons();
    }

    public TextField getConfigPath() {
        return configPath;
    }

    public void setConfigPath(TextField configPath) {
        this.configPath = configPath;
    }

    public TextField getRegCardPath() {
        return regCardPath;
    }

    public void setRegCardPath(TextField regCardPath) {
        this.regCardPath = regCardPath;
    }

    public TextField getHooksPath() {
        return hooksPath;
    }

    public void setHooksPath(TextField hooksPath) {
        this.hooksPath = hooksPath;
    }

    public TextField getDocPath() {
        return docPath;
    }

    public void setDocPath(TextField docPath) {
        this.docPath = docPath;
    }


}
