package com.medicos.padron;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

    public class MedicoController {
        @FXML private TextField txtNombre, txtCedula, txtEspecialidad, txtInstitucion, txtBuscar;
        @FXML private ComboBox<String> comboContrato;
        @FXML private TableView<Medico> tablaMedicos;
        @FXML private TableColumn<Medico, String> colCedula, colNombre, colEspecialidad, colInstitucion, colContrato;

        private ObservableList<Medico> listaMedicos = FXCollections.observableArrayList();

        @FXML
        public void initialize() {
            // Llenar ComboBox
            comboContrato.setItems(FXCollections.observableArrayList("Base", "Contrato", "Honorarios"));

            // Vincular columnas con atributos de la clase Medico
            colCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
            colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            colEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
            colInstitucion.setCellValueFactory(new PropertyValueFactory<>("institucion"));
            colContrato.setCellValueFactory(new PropertyValueFactory<>("tipoContrato"));

            tablaMedicos.setItems(listaMedicos);
        }

        @FXML
        private void registrarMedico() {
            if (txtNombre.getText().isEmpty() || txtCedula.getText().isEmpty() || comboContrato.getValue() == null) {
                mostrarAlerta("Error", "Completa nombre, cédula y contrato.");
                return;
            }

            // Validación de cédula única
            for (Medico m : listaMedicos) {
                if (m.getCedula().equals(txtCedula.getText())) {
                    mostrarAlerta("Error", "La cédula ya existe.");
                    return;
                }
            }

            listaMedicos.add(new Medico(
                    txtNombre.getText(), txtCedula.getText(),
                    txtEspecialidad.getText(), txtInstitucion.getText(),
                    comboContrato.getValue()));

            txtNombre.clear(); txtCedula.clear(); txtEspecialidad.clear(); txtInstitucion.clear();
        }

        @FXML
        private void onBusquedaKey() {
            String filtro = txtBuscar.getText().toLowerCase();
            FilteredList<Medico> filtrados = new FilteredList<>(listaMedicos, p -> {
                if (filtro == null || filtro.isEmpty()) return true;
                return p.getEspecialidad().toLowerCase().contains(filtro);
            });
            tablaMedicos.setItems(filtrados);
        }

        private void mostrarAlerta(String titulo, String msg) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle(titulo);
            alert.setContentText(msg);
            alert.showAndWait();
        }
    }

