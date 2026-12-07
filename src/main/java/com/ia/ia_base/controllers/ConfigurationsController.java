package com.ia.ia_base.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ConfigurationsController extends BaseController{
    @FXML
    private Button DashboardWindowButton;

    @FXML
    private Button PortfolioWindowButton;

    @FXML
    public Button RiskAnalysisWindowButton;

    @FXML
    public Button ScreenerWindowButton;

    @FXML
    public Button ConfigurationsWindowButton;

    @Override
    public void initialize(java.net.URL location, java.util.ResourceBundle resources) {
        setupActions();
    }

    private void setupActions() {
        DashboardWindowButton.setOnAction(e -> openDashboardWindow());
        PortfolioWindowButton.setOnAction(e -> openPrtfolioWindow());
        RiskAnalysisWindowButton.setOnAction(e -> openRiskAnalysisWindow());
        ScreenerWindowButton.setOnAction(e -> openScreenerWindow());
        ConfigurationsWindowButton.setOnAction(e -> openConfigurationsWindow());
    }

    private void openDashboardWindow() {
        changeScene("views/DashboardView.fxml");
        if (stage != null) {
            stage.setTitle("Dashboard");
        }
    }

    private void openPrtfolioWindow() {
        changeScene("views/HoldingsView.fxml");
        if (stage != null) {
            stage.setTitle("Porftolio");
        }
    }

    private void openRiskAnalysisWindow() {
        changeScene("views/RiskAnalysisView.fxml");
        if (stage != null) {
            stage.setTitle("Risk Analysis");
        }
    }

    private void openScreenerWindow() {
        changeScene("views/ScreenerView.fxml");
        if (stage != null) {
            stage.setTitle("Screener");
        }
    }

    private void openConfigurationsWindow() {
        changeScene("views/ConfigurationsView.fxml");
        if (stage != null) {
            stage.setTitle("Configurations");
        }
    }
}
