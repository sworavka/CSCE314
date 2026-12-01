package app;

import javafx.application.Application;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;
import model.Scoreboard;

public class App extends Application {

    private static final PseudoClass ERROR = PseudoClass.getPseudoClass("error");

    private Scoreboard scoreboard = new Scoreboard();

    @FXML
    private TextField awayBox;

    @FXML
    private Label awayLabel;

    @FXML 
    private Spinner<Integer> awayPtsScored;

    @FXML
    private Label awayScore;

    @FXML 
    private Label errorBox;

    @FXML
    private TextField homeBox;

    @FXML
    private Label homeLabel;

    @FXML 
    private Spinner<Integer> homePtsScored;

    @FXML 
    private Label homeScore;

    @FXML
    private Label lastOp;

    @FXML 
    private Label SBHomeLabel;

    @FXML
    private Label SBAwayLabel;

    @FXML
    private Label SBHomeScore;

    @FXML
    private Label SBAwayScore;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loaderSB = new FXMLLoader(getClass().getResource("/view/scoreboard.fxml"));
        FXMLLoader loaderOP = new FXMLLoader(getClass().getResource("/view/operator.fxml"));
        loaderSB.setController(this);
        loaderOP.setController(this);

        Parent rootSB = loaderSB.load();
        Parent rootOP = loaderOP.load();

        SBHomeLabel.textProperty().bind(homeLabel.textProperty());
        SBAwayLabel.textProperty().bind(awayLabel.textProperty());
        SBHomeScore.textProperty().bind(homeScore.textProperty());
        SBAwayScore.textProperty().bind(awayScore.textProperty());

        homePtsScored.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,6,0));
        awayPtsScored.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,6,0));
        homePtsScored.setEditable(true);
        awayPtsScored.setEditable(true);

        Scene sceneSB = new Scene(rootSB);
        Scene sceneOP = new Scene(rootOP);
        stage.setTitle("Operator View");
        stage.setScene(sceneOP);
        stage.show();
        stage.setMinWidth(stage.getWidth());
        stage.setMinHeight(stage.getHeight());

        Stage SBStage = new Stage();
        SBStage.setTitle("Scoreboard");
        SBStage.setScene(sceneSB);
        SBStage.show();
        SBStage.setMinWidth(SBStage.getWidth());
        SBStage.setMinHeight(SBStage.getHeight());

        refreshLastOp();
    }

    @FXML
    private void handleSetTeamNames(ActionEvent event){
        String homeTeamName = homeBox.getText();
        String awayTeamName = awayBox.getText();
        try{
            scoreboard.setTeamNames(homeTeamName, awayTeamName);
            homeLabel.setText(homeTeamName);
            awayLabel.setText(awayTeamName);
            clearError();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
        refreshLastOp();
    }

    @FXML 
    private void handleScoreHome(ActionEvent event){
        int homePts = homePtsScored.getValue();
        try{
            scoreboard.addPointsToHome(homePts);
            homeScore.setText(String.valueOf(scoreboard.getHomeScore()));
            clearError();
        } catch (IllegalArgumentException | IllegalStateException e) {
            showError(e.getMessage());
        }
        refreshLastOp();
    }

    @FXML 
    private void handleScoreAway(ActionEvent event){
        int awayPts = awayPtsScored.getValue();
        try{
            scoreboard.addPointsToAway(awayPts);
            awayScore.setText(String.valueOf(scoreboard.getAwayScore()));
            clearError();
        } catch (IllegalArgumentException | IllegalStateException e) {
            showError(e.getMessage());
        }
        refreshLastOp();
    }

    @FXML 
    private void handleUndo(ActionEvent event){
        try{
            scoreboard.undoLast();
            homeScore.setText(String.valueOf(scoreboard.getHomeScore()));
            awayScore.setText(String.valueOf(scoreboard.getAwayScore()));
            clearError();
        } catch (IllegalStateException e) {
            showError(e.getMessage());
        }
        refreshLastOp();
    }

    @FXML 
    private void handleReset(ActionEvent event){
        try{
            scoreboard.clearGame();
            homeScore.setText(String.valueOf(scoreboard.getHomeScore()));
            awayScore.setText(String.valueOf(scoreboard.getAwayScore()));
            clearError();
        } catch (IllegalStateException e) {
            showError(e.getMessage());
        }
        refreshLastOp();
    }

    @FXML
    private void showError(String message) {
        errorBox.setText(message);
        errorBox.pseudoClassStateChanged(ERROR, true);
    }

    @FXML
    private void clearError() {
        errorBox.setText("All clear.");
        errorBox.pseudoClassStateChanged(ERROR, false);
    }

    @FXML
    private void refreshLastOp(){
        lastOp.setText(scoreboard.getLastOperation());
    }
}
