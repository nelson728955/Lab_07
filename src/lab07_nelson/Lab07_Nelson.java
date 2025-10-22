/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab07_nelson;

import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 6317924
 */
public class Lab07_Nelson extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
       
      Pane pane = new Pane();
      Circle circle = new Circle(100, 100, 20);

      circle.setFill(Color.BLACK);
    pane.getChildren().addAll(circle);

Path path = new Path();
     path.getElements().add (new MoveTo (100, 100));
     path.getElements().add (new LineTo (500, 100));
     path.getElements().add (new LineTo (500, 350));
     path.getElements().add (new LineTo (100, 350));
     path.getElements().add (new LineTo (100, 100));

PathTransition pt = new PathTransition();
pt.setDuration(Duration.millis(3900));
pt.setPath(path);
pt.setNode(circle);
pt.setCycleCount(Timeline.INDEFINITE);

Ellipse eclipse = new Ellipse(70, 20) ;
eclipse.setCenterX(300);
eclipse.setCenterY(225);
eclipse.setFill(Color.RED);
pane.getChildren().addAll(eclipse);

FadeTransition ft = new FadeTransition();
ft.setNode(eclipse);
ft.setDuration(Duration.millis(1200));
ft.setFromValue(1);
ft.setToValue(0.5);
ft.autoReverseProperty();

ScaleTransition st = new ScaleTransition();
st.setNode(eclipse);
st.setDuration(Duration.millis(750));
st.setToX(2);
st.setToY(2);
st.autoReverseProperty();

RotateTransition rt = new RotateTransition();
rt.setNode(eclipse);
rt.setDuration(Duration.millis(1200));
rt.setFromAngle(0);
rt.setByAngle(360);

TranslateTransition tt = new TranslateTransition();
tt.setNode(eclipse);
tt.setDuration(Duration.millis(750));
tt.setToY(-50);

SequentialTransition seq = new SequentialTransition(ft, st, rt, tt);
seq.setCycleCount(Timeline.INDEFINITE);

Button start = new Button("Start");
Button reset = new Button("Reset");
Button exit = new Button("Exit");

start.setOnAction(e -> {
    pt.play();
    seq.play();
});

reset.setOnAction(e -> {
    pt.playFrom(Duration.ZERO);
    seq.playFrom(Duration.ZERO);
});

exit.setOnAction(e -> {
    pt.stop();
    seq.stop();
});

HBox hb = new HBox(start, reset, exit);
BorderPane root = new BorderPane();
root.setTop(pane);
root.setCenter(hb);
hb.setAlignment(Pos.CENTER);
Scene scene = new Scene(root, 600, 600);
stage.setTitle("PathTransitionDemo");
stage.setScene(scene);
stage.show();
 }
 
    
}
