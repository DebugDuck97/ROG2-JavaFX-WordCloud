package ch.zhaw.it.prog2.wordcloud;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainWindowController {
    @FXML
    public Label labelTitle;
    @FXML
    public TextField textEntry;
    @FXML
    public TextArea textHistory;

    public void initialize() {
        labelTitle.textProperty().bind(textEntry.textProperty());
    }

    @FXML
    public void addText() {
        textHistory.appendText(textEntry.getText() + System.lineSeparator());
    }

    @FXML
    public void clearTextEntry() {
        textEntry.clear();
    }
}
