package teoria.labuivjfxnomina1;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class NominaController implements Initializable {

    @FXML
    private Button btnSalir;
    @FXML
    private Button btnBuscar;
    @FXML
    private Button btnNuevo;
    @FXML
    private TextField txtMatricula, txtNombre, txtApellidos, txtHorasTrabajadas, txtBuscar;
    @FXML
    private ComboBox<String> cboPuesto;
    @FXML
    private TableView<Empleado> tblListaDeEmpleados;
    @FXML
    private TableColumn<Empleado, String> colMatricula;
    @FXML
    private TableColumn<Empleado, String> colNombre;
    @FXML
    private TableColumn<Empleado, String> colApellidos;
    @FXML
    private TableColumn<Empleado, String> colPuesto;
    @FXML
    private TableColumn<Empleado, Double> colHorasTrabajadas;
    @FXML
    private TableColumn<Empleado, Double> colPagoXHora;
    @FXML
    private TableColumn<Empleado, Double> colSalarioNeto;
    @FXML
    private Button btnEditar;
    private Empleado empleadoEnEdicion = null;
    /*
     *Lista observable que almacena los empleados
     */
    private ObservableList<Empleado> listaEmpleados;
    /**
     * Lista auxiliar para mostrar resultados filtrados
     */
    private ObservableList<Empleado> listaFiltrada = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cboPuesto.getItems().addAll("Administrador", "Gerente", "Empleado");

        //Establece el valor predeterminado
        cboPuesto.getSelectionModel().select("Administrador");

        //Relacionar cada columna con el atributo  correspondiente
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        colPuesto.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        colHorasTrabajadas.setCellValueFactory(new PropertyValueFactory<>("horasTrabajadas"));
        colPagoXHora.setCellValueFactory(new PropertyValueFactory<>("pagoXHoras"));
        colSalarioNeto.setCellValueFactory(new PropertyValueFactory<>("salarioNeto"));

        //Crear la lista observable
        listaEmpleados = FXCollections.observableArrayList();

        //Asignar la lista al TableView
        tblListaDeEmpleados.setItems(listaEmpleados);
    }
    
    @FXML
    protected void onAgregarEmpleadoButtonClick() {

        String matricula = txtMatricula.getText();
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String puesto = cboPuesto.getValue();
        double horasTrabajadas = Double.parseDouble(txtHorasTrabajadas.getText());

        double pagoXHora = 800.0;

        if (empleadoEnEdicion == null) {
            //Crear el objeto
            Empleado empleado = new Empleado(matricula, nombre, apellidos, puesto, horasTrabajadas, pagoXHora);
            listaEmpleados.add(empleado);

        } else {
            // EDITAR EMPLEADO EXISTENTE 
            empleadoEnEdicion.setNombre(nombre);
            empleadoEnEdicion.setApellidos(apellidos);
            empleadoEnEdicion.setPuesto(puesto);
            empleadoEnEdicion.setHorasTrabajadas(horasTrabajadas);

            // Refrescar tabla
            tblListaDeEmpleados.refresh();

            // Salir de modo edición
            empleadoEnEdicion = null;
            txtMatricula.setDisable(false);
        }

    }

    @FXML
    protected void limpiarFormulario() {
        // Limpiar los campos de texto
        txtMatricula.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtHorasTrabajadas.setText("");
        txtMatricula.requestFocus();
    }

    @FXML
    protected void onSalirButtonClick() {
        // Cierra la ventana principal
        Stage stage = (Stage) btnSalir.getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void onEliminarEmpleadoButtonClick() {
        // Obtenemos el empleado actualmente seleccionado en el TableView
        Empleado empleadoSeleccionado = tblListaDeEmpleados.getSelectionModel().getSelectedItem();

        // Validamos que realmente se seleccionó algo
        if (empleadoSeleccionado == null) {
            // importa el paquete correspondiente para que no te marque error
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Sin selección");
            alert.setHeaderText(null);
            alert.setContentText("Debes seleccionar un empleado para poderlo eliminar");
            alert.showAndWait();
            return;
        }

        // Mostrar confirmación antes de eliminar
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Deseas eliminar el empleado: "
                + empleadoSeleccionado.getNombre() + " "
                + empleadoSeleccionado.getApellidos());

        // importa los paquetes correspondientes
        Optional<ButtonType> resultado = confirmacion.showAndWait();

        // Si el usuario confirma, se elimina de la lista observable
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            listaEmpleados.remove(empleadoSeleccionado);

            Alert informacion = new Alert(Alert.AlertType.INFORMATION);
            informacion.setTitle("Eliminación exitosa");
            informacion.setHeaderText(null);
            informacion.setContentText("El empleado fue eliminado correctamente.");
            informacion.showAndWait();
        }
    }// fin del método eliminar

    @FXML
    protected void onBuscarEmpleadoButtonClick() {
        // Obtener el texto escrito por el usuario
        String textoBusqueda = txtBuscar.getText().trim().toLowerCase();

        // Si el campo está vacío, mostrar todos los empleados
        if (textoBusqueda.isEmpty()) {
            tblListaDeEmpleados.setItems(listaEmpleados);
            return;
        }

        // Limpiar resultados anteriores
        listaFiltrada.clear();

        // Recorrer la lista maestra y buscar coincidencias
        for (Empleado empleado : listaEmpleados) {
            boolean coincideMatricula = empleado.getMatricula().toLowerCase().contains(textoBusqueda);
            boolean coincideNombre = empleado.getNombre().toLowerCase().contains(textoBusqueda);

            if (coincideMatricula || coincideNombre) {
                listaFiltrada.add(empleado);
            }
        }

        // Actualizar setItems(listaFiltrada)
        tblListaDeEmpleados.setItems(listaFiltrada);
    }

    @FXML
    protected void onMostrarTodosButtonClick() {
        txtBuscar.clear();
        tblListaDeEmpleados.setItems(listaEmpleados);
    }

    @FXML
    protected void onEditarButtonClick() {

        Empleado seleccionado = tblListaDeEmpleados.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Selecciona un empleado para editar");
            alert.showAndWait();
            return;
        }

        empleadoEnEdicion = seleccionado;

        txtMatricula.setText(seleccionado.getMatricula());
        txtNombre.setText(seleccionado.getNombre());
        txtApellidos.setText(seleccionado.getApellidos());
        txtHorasTrabajadas.setText(String.valueOf(seleccionado.getHorasTrabajadas()));
        cboPuesto.setValue(seleccionado.getPuesto());

        txtMatricula.setDisable(true);
    }
}
