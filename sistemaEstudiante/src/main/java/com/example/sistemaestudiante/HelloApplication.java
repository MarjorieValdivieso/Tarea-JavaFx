import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    // ESTRUCTURA DE LA APLICACION

    private TextField txtNombre, txtEdad;
    private TextField txtNum1, txtNum2, txtResultado;

    private ComboBox<String> cmbCarrera;
    private ComboBox<String> cmbNivel;
    private ComboBox<String> cmbOperacion;

    private ListView<String> listaMaterias;
    private ListView<String> listaHistorial;

    private Label lblMensaje;
    private Label lblUltimo;

    @Override
    public void start(Stage stage) {

        // 2.1 Label — Etiqueta de texto

        Label titulo = new Label("Sistema Estudiantil");

        titulo.setStyle(
                "-fx-text-fill:#ffffff;" +
                        "-fx-font-family:Monospace;" +
                        "-fx-font-size:20px;"
        );

        Label lblNombre = new Label("Nombre");
        Label lblEdad = new Label("Edad");
        Label lblCarrera = new Label("Carrera");
        Label lblNivel = new Label("Nivel");

        Label lblNum1 = new Label("Numero 1");
        Label lblNum2 = new Label("Numero 2");

        Label lblOperacion = new Label("Operacion");
        Label lblResultado = new Label("Resultado");
        Label lblHistorial = new Label("Historial");

        Label[] labels = {
                lblNombre,lblEdad,lblCarrera,
                lblNivel,lblNum1,lblNum2,
                lblOperacion,lblResultado,
                lblHistorial
        };

        for(Label l : labels){

            l.setStyle(

                    "-fx-text-fill:#ffffff;" +
                            "-fx-font-family:Monospace;" +
                            "-fx-font-size:14px;"

            );

        }

        lblMensaje = new Label();

        lblMensaje.setStyle(

                "-fx-text-fill:#ffffff;" +
                        "-fx-font-family:Monospace;" +
                        "-fx-font-size:14px;"

        );

        lblUltimo = new Label();

        lblUltimo.setStyle(

                "-fx-text-fill:#ffffff;" +
                        "-fx-font-family:Monospace;" +
                        "-fx-font-size:14px;"

        );

        // 2.2 TextField — Caja de texto

        txtNombre = new TextField();
        txtEdad = new TextField();

        txtNum1 = new TextField();
        txtNum2 = new TextField();

        txtResultado = new TextField();

        txtResultado.setEditable(false);

        // 2.3 ComboBox — Lista desplegable

        cmbCarrera = new ComboBox<>(

                FXCollections.observableArrayList(

                        "Software",
                        "Sistemas",
                        "Industrial"

                )

        );

        cmbNivel = new ComboBox<>(

                FXCollections.observableArrayList(

                        "1er Sem",
                        "3er Sem",
                        "5to Sem"

                )

        );

        cmbOperacion = new ComboBox<>(

                FXCollections.observableArrayList(

                        "Suma",
                        "Resta",
                        "Multiplicacion",
                        "Division",
                        "Potencia",
                        "Raiz",
                        "Modulo",
                        "Promedio"

                )

        );

        // 2.4 ListView — Lista de elementos

        listaMaterias = new ListView<>(

                FXCollections.observableArrayList(

                        "Programacion",
                        "Base Datos",
                        "Redes",
                        "Matematicas"

                )

        );

        listaMaterias.getSelectionModel()
                .setSelectionMode(
                        SelectionMode.MULTIPLE
                );

        listaHistorial = new ListView<>();

        listaMaterias.setPrefHeight(120);

        listaHistorial.setPrefHeight(150);

        // 2.5 Button — Boton

        Button btnRegistrar =
                new Button("Registrar");

        Button btnCalcular =
                new Button("Calcular");

        Button btnLimpiarEncuesta =
                new Button("Limpiar Encuesta");

        Button btnLimpiarCalculo =
                new Button("Limpiar Calculo");

        Button btnBorrar =
                new Button("Borrar Historial");

        Button[] botones = {

                btnRegistrar,
                btnCalcular,
                btnLimpiarEncuesta,
                btnLimpiarCalculo,
                btnBorrar

        };

        for(Button b : botones){

            b.setStyle(

                    "-fx-cursor:hand;" +
                            "-fx-font-family:Monospace;" +
                            "-fx-font-size:14px;"

            );

        }

        btnRegistrar.setOnAction(
                e -> registrar()
        );

        btnCalcular.setOnAction(
                e -> calcular()
        );

        btnLimpiarEncuesta.setOnAction(
                e -> limpiarEncuesta()
        );

        btnLimpiarCalculo.setOnAction(
                e -> limpiarCalculo()
        );

        btnBorrar.setOnAction(
                e -> listaHistorial
                        .getItems()
                        .clear()
        );

        // 4. LAYOUTS — DISTRIBUCION DE PANTALLA

        VBox encuesta = new VBox(

                10,

                lblNombre,
                txtNombre,

                lblEdad,
                txtEdad,

                lblCarrera,
                cmbCarrera,

                lblNivel,
                cmbNivel,

                listaMaterias,

                btnRegistrar,

                btnLimpiarEncuesta

        );

        encuesta.setPadding(
                new Insets(15)
        );

        VBox calculadora = new VBox(

                10,

                lblNum1,
                txtNum1,

                lblNum2,
                txtNum2,

                lblOperacion,
                cmbOperacion,

                btnCalcular,

                lblResultado,
                txtResultado,

                lblUltimo,

                lblHistorial,
                listaHistorial,

                btnLimpiarCalculo,

                btnBorrar

        );

        calculadora.setPadding(
                new Insets(15)
        );

        HBox contenido =

                new HBox(
                        20,
                        encuesta,
                        calculadora
                );

        contenido.setAlignment(
                Pos.CENTER
        );

        VBox root =

                new VBox(
                        20,
                        titulo,
                        contenido,
                        lblMensaje
                );

        // 6. ESTILOS CSS (setStyle)

        root.setStyle(

                "-fx-background-color:#1a1a2e;" +
                        "-fx-padding:10 15 10 15;"

        );

        encuesta.setStyle(

                "-fx-border-color:#0000ff;" +
                        "-fx-border-width:2;" +
                        "-fx-border-radius:8;" +
                        "-fx-padding:10 15 10 15;"

        );

        calculadora.setStyle(

                "-fx-border-color:#0000ff;" +
                        "-fx-border-width:2;" +
                        "-fx-border-radius:8;" +
                        "-fx-padding:10 15 10 15;"

        );

        Scene scene =
                new Scene(
                        root,
                        950,
                        650
                );

        stage.setScene(scene);

        stage.setTitle(
                "Sistema Estudiantil"
        );

        stage.show();

    }

    // 3. TOMAR INFORMACION Y CONVERTIR PARA CALCULOS
    // 3.1 Metodos de conversion

    public void registrar(){

        try{

            String nombre =
                    txtNombre.getText().trim();

            int edad =
                    Integer.parseInt(

                            txtEdad
                                    .getText()
                                    .trim()

                    );

            lblMensaje.setText(

                    "Registro guardado: "
                            + nombre
                            + " Edad: "
                            + edad

            );

        }

        catch(Exception e){

            lblMensaje.setText(
                    "Datos incorrectos"
            );

        }

    }

    // 5. OPERACIONES MATEMATICAS IMPLEMENTADAS

    public void calcular(){

        try{

            double n1 =
                    Double.parseDouble(
                            txtNum1.getText().trim()
                    );

            double n2 =
                    Double.parseDouble(
                            txtNum2.getText().trim()
                    );

            double r = 0;

            String op =
                    cmbOperacion.getValue();

            if(op.equals("Suma"))
                r=n1+n2;

            else if(op.equals("Resta"))
                r=n1-n2;

            else if(op.equals("Multiplicacion"))
                r=n1*n2;

            else if(op.equals("Division"))
                r=n1/n2;

            else if(op.equals("Potencia"))
                r=Math.pow(n1,n2);

            else if(op.equals("Raiz"))
                r=Math.sqrt(n1);

            else if(op.equals("Modulo"))
                r=n1%n2;

            else if(op.equals("Promedio"))
                r=(n1+n2)/2.0;

            txtResultado.setText(
                    String.format("%.2f",r)
            );

            listaHistorial
                    .getItems()
                    .add(
                            n1+" "+op+" "+n2+" = "+r
                    );

        }

        catch(Exception e){

            lblMensaje.setText(
                    "Ingrese datos validos"
            );

        }

    }

    public void limpiarEncuesta(){

        txtNombre.clear();

        txtEdad.clear();

        cmbCarrera.setValue(null);

        cmbNivel.setValue(null);

    }

    public void limpiarCalculo(){

        txtNum1.clear();

        txtNum2.clear();

        txtResultado.clear();

        cmbOperacion.setValue(null);

    }

    public static void main(String[] args){

        launch(args);

    }

}