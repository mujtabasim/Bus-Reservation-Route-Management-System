package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.animation.ScaleTransition;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

final class SmartBusViewBuilder {

    private SmartBusViewBuilder() {
    }

    static VBox page(String title, String subtitle, Node... content) {
        Label heading = new Label(title);
        heading.getStyleClass().add("page-title");
        Label description = new Label(subtitle);
        description.getStyleClass().add("page-subtitle");

        VBox page = new VBox(20, new VBox(5, heading, description));
        page.getStyleClass().add("page");
        page.getChildren().addAll(content);
        return page;
    }

    static VBox card(Node... content) {
        VBox card = new VBox(14, content);
        card.getStyleClass().add("card");
        return card;
    }

    static HBox toolbar(Node... content) {
        HBox toolbar = new HBox(10, content);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.getStyleClass().add("toolbar");
        return toolbar;
    }

    static Button button(String text, String styleClass) {
        Button button = new Button(text);
        button.getStyleClass().add(styleClass);
        button.setPadding(new Insets(9, 14, 9, 14));
        button.setOnMouseEntered(event -> animateScale(button, 1.025));
        button.setOnMouseExited(event -> animateScale(button, 1));
        return button;
    }

    private static void animateScale(Node node, double scale) {
        ScaleTransition transition = new ScaleTransition(Duration.millis(130), node);
        transition.setToX(scale);
        transition.setToY(scale);
        transition.play();
    }

    static void grow(Node node) {
        HBox.setHgrow(node, Priority.ALWAYS);
    }
}
