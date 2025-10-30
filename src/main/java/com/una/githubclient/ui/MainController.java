package com.una.githubclient.ui;

import com.una.githubclient.domain.LanguageStats;
import com.una.githubclient.domain.Repo;
import com.una.githubclient.domain.User;
import com.una.githubclient.service.GitHubApi;
import com.una.githubclient.util.Formatter;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MainController {

    @FXML private TextField usernameField;
    @FXML private Label statusLabel;
    @FXML private HBox profileBox;
    @FXML private ImageView avatarView;
    @FXML private Label nameLabel, bioLabel, locationLabel, blogLabel, datesLabel;
    @FXML private PieChart languageChart;
    @FXML private TableView<Repo> reposTable;
    @FXML private TableColumn<Repo, String> repoNameCol, langCol, updatedCol;
    @FXML private TableColumn<Repo, Integer> starsCol, forksCol;

    private final GitHubApi api = new GitHubApi();

    @FXML
    public void initialize() {
        repoNameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        langCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLanguage()));
        starsCol.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getStars()).asObject());
        forksCol.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getForks()).asObject());
        updatedCol.setCellValueFactory(c -> new SimpleStringProperty(Formatter.formatDate(c.getValue().getUpdatedAt())));
    }

    @FXML
    private void onSearch() {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            statusLabel.setText("⚠️ Ingresa un nombre de usuario.");
            return;
        }

        resetUI();
        statusLabel.setText("🔍 Cargando...");

        CompletableFuture.runAsync(() -> {
            try {
                User user = api.fetchUser(username);
                List<Repo> repos = api.fetchRepos(username);
                Platform.runLater(() -> showData(user, repos));
            } catch (Exception e) {
                Platform.runLater(() -> statusLabel.setText("❌ " + e.getMessage()));
            }
        });
    }

    private void resetUI() {
        profileBox.setVisible(false);
        languageChart.setVisible(false);
        reposTable.setVisible(false);
    }

    private void showData(User user, List<Repo> repos) {
        nameLabel.setText(user.getName() != null ? user.getName() : user.getLogin());
        bioLabel.setText(user.getBio() != null ? user.getBio() : "");
        locationLabel.setText(user.getLocation() != null ? "📍 " + user.getLocation() : "");
        blogLabel.setText(user.getBlogUrl() != null && !user.getBlogUrl().isEmpty() ? "🌐 " + user.getBlogUrl() : "");
        datesLabel.setText("📅 Creado: " + Formatter.formatDate(user.getCreatedAt()));

        if (user.getAvatarUrl() != null) {
            avatarView.setImage(new Image(user.getAvatarUrl(), true));
        }

        profileBox.setVisible(true);

        LanguageStats stats = new LanguageStats();
        repos.forEach(r -> stats.addLanguage(r.getLanguage()));
        languageChart.setData(FXCollections.observableArrayList(
            stats.getCounts().entrySet().stream()
                .map(e -> new PieChart.Data(e.getKey(), e.getValue()))
                .toList()
        ));
        languageChart.setVisible(true);

        reposTable.setItems(FXCollections.observableArrayList(repos));
        reposTable.setVisible(true);

        statusLabel.setText("✅ Listo");
    }
}