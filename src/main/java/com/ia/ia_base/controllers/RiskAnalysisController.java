package com.ia.ia_base.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class RiskAnalysisController extends BaseController{
    @FXML
    private Button DashboardWindowButton;

    @FXML
    private Button PortfolioWindowButton;

    @FXML
    public Button RiskAnalysisWindowButton;

    @FXML
    public Button ScreenerWindowButton;

    @FXML
    public Button ConfiguraitonsWindowButton;

    @Override
    public void initialize(java.net.URL location, java.util.ResourceBundle resources) {
        setupActions();
    }

    private void setupActions() {
        DashboardWindowButton.setOnAction(e -> openDashboardWindow());
        PortfolioWindowButton.setOnAction(e -> openPrtfolioWindow());
        RiskAnalysisWindowButton.setOnAction(e -> openRiskAnalysisWindow());
        ScreenerWindowButton.setOnAction(e -> openScreenerWindow());
        ConfiguraitonsWindowButton.setOnAction(e -> openConfiguraitonsWindow());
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
            stage.setTitle("Holdings");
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

    private void openConfiguraitonsWindow() {
        changeScene("views/ConfigurationsView.fxml");
        if (stage != null) {
            stage.setTitle("Configuraitons");
        }
    }
}
