import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class main extends Application {
   private ObservableList<jugador> jugadores = FXCollections.observableArrayList();
   private TextField txtnombre = new TextField();
   private TextField txtnivel = new TextField();
   private TextField txtPuntaje = new TextField();
   @Override
   
   public void start(Stage stage) {
       GridPane formulario = new GridPane();
       formulario.setHgap(10);
       formulario.setVgap(10);
       formulario.add(new Label("nombre:"), 0, 0);
       formulario.add(txtnombre, 1, 0);
       formulario.add(new Label("nivel:"), 0, 1);
       formulario.add(txtnivel, 1, 1);
       formulario.add(new Label("Puntaje:"), 0, 2);
       formulario.add(txtPuntaje, 1, 2);
       Button btnAgregar = new Button("Agregar");
       Button btnOrdenar = new Button("Ordenar por puntaje");
       btnAgregar.setOnAction(e -> agregarjugador());
       btnOrdenar.setOnAction(e -> ordenarPorPuntaje());
       HBox botones = new HBox(10, btnAgregar, btnOrdenar);
       TableView<jugador> tabla = new TableView<>();
       tabla.setItems(jugadores);
       TableColumn<jugador, String> colnombre = new TableColumn<>("nombre");
       colnombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
       TableColumn<jugador, Integer> colnivel = new TableColumn<>("nivel");
       colnivel.setCellValueFactory(new PropertyValueFactory<>("nivel"));
       TableColumn<jugador, Integer> colPuntaje = new TableColumn<>("Puntaje");
       colPuntaje.setCellValueFactory(new PropertyValueFactory<>("puntaje"));
       tabla.getColumns().add(colnombre);
       tabla.getColumns().add(colnivel);
       tabla.getColumns().add(colPuntaje);
       VBox raiz = new VBox(15, formulario, botones, tabla);
       raiz.setPadding(new Insets(15));
       stage.setTitle("registro de jugadores");
       stage.setScene(new Scene(raiz, 450, 450));
       stage.show();
   }
   
   private void agregarjugador() {
       String nombre = txtnombre.getText().trim();
       if (nombre.isEmpty()) {
           mostrarError("el nombre no puede estar vacio.");
           return;
       }
       int nivel;
       int puntaje;
       try {
           nivel = Integer.parseInt(txtnivel.getText().trim());
           puntaje = Integer.parseInt(txtPuntaje.getText().trim());
       } catch (NumberFormatException ex) {
           mostrarError("el nivel y el puntaje deben ser numeros enteros.");
           return;
       }
       if (nivel < 0 || puntaje < 0) {
           mostrarError("el nivel y el puntaje no pueden ser negativos.");
           return;
       }
       jugadores.add(new jugador(nombre, nivel, puntaje));
       txtnombre.clear();
       txtnivel.clear();
       txtPuntaje.clear();
   }
   
   private void ordenarPorPuntaje() {
       jugadores.sort((a, b) -> Integer.compare(b.getpuntuaje(), a.getpuntuaje()));
   }
   
   private void mostrarError(String mensaje) {
       Alert alerta = new Alert(Alert.AlertType.ERROR);
       alerta.setTitle("Error");
       alerta.setHeaderText(null);
       alerta.setContentText(mensaje);
       alerta.showAndWait();
   }
   
   public static void main(String[] args) {
       launch(args);
   }
}