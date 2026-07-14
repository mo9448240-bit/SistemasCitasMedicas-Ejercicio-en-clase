package application.controller;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import javafx.scene.control.cell.PropertyValueFactory;

import model.Cita;
import model.HorarioOcupadoException;
import util.ArchivoCitas;


public class PrincipalController implements Initializable {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtPaciente;
    @FXML private TextField txtCedula;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtHora;

    @FXML private ComboBox<String> cbMedico;
    @FXML private ComboBox<String> cbEspecialidad;
    @FXML private ComboBox<String> cbEstado;

    @FXML private DatePicker dpFecha;
    @FXML private TextArea txtMotivo;

    @FXML private TableView<Cita> tabla;

    @FXML private TableColumn<Cita,String> colCodigo;
    @FXML private TableColumn<Cita,String> colPaciente;
    @FXML private TableColumn<Cita,String> colMedico;
    @FXML private TableColumn<Cita,String> colEspecialidad;
    @FXML private TableColumn<Cita,String> colFecha;
    @FXML private TableColumn<Cita,String> colHora;
    @FXML private TableColumn<Cita,String> colEstado;


    private ObservableList<Cita> lista =
            FXCollections.observableArrayList();


    @Override
    public void initialize(URL url, ResourceBundle rb) {

        cbMedico.getItems().addAll(
                "Dr. Perez",
                "Dra. Gomez",
                "Dr. Martinez"
        );

        cbEspecialidad.getItems().addAll(
                "General",
                "Cardiologia",
                "Pediatria"
        );

        cbEstado.getItems().addAll(
                "Programada",
                "Atendida",
                "Cancelada"
        );

        cbEstado.setValue("Programada");


        colCodigo.setCellValueFactory(
                new PropertyValueFactory<>("codigo"));

        colPaciente.setCellValueFactory(
                new PropertyValueFactory<>("paciente"));

        colMedico.setCellValueFactory(
                new PropertyValueFactory<>("medico"));

        colEspecialidad.setCellValueFactory(
                new PropertyValueFactory<>("especialidad"));

        colFecha.setCellValueFactory(
                new PropertyValueFactory<>("fecha"));

        colHora.setCellValueFactory(
                new PropertyValueFactory<>("hora"));

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado"));


        tabla.setItems(lista);

    }


    @FXML
    private void registrar(){

        try{

            if(txtCodigo.getText().isEmpty()
                    || txtPaciente.getText().isEmpty()
                    || cbMedico.getValue()==null
                    || dpFecha.getValue()==null){

                error("Complete los campos obligatorios");
                return;
            }


            for(Cita c: lista){

                if(c.getCodigo().equals(txtCodigo.getText())){

                    error("Codigo repetido");
                    return;
                }


                if(c.getMedico().equals(cbMedico.getValue())
                && c.getFecha().equals(dpFecha.getValue().toString())
                && c.getHora().equals(txtHora.getText())){

                    throw new HorarioOcupadoException(
                    "Horario ocupado");
                }

            }


            Cita c = new Cita(
                    txtCodigo.getText(),
                    txtPaciente.getText(),
                    txtCedula.getText(),
                    txtTelefono.getText(),
                    cbMedico.getValue(),
                    cbEspecialidad.getValue(),
                    dpFecha.getValue().toString(),
                    txtHora.getText(),
                    txtMotivo.getText(),
                    cbEstado.getValue()
            );


            lista.add(c);

            limpiar();


        }catch(HorarioOcupadoException e){

            error(e.getMessage());

        }catch(Exception e){

            error("Error al registrar");
        }

    }



    @FXML
    private void cancelar(){

        Cita c = tabla.getSelectionModel().getSelectedItem();

        if(c!=null){

            c.setEstado("Cancelada");
            tabla.refresh();

        }else{

            error("Seleccione una cita");
        }

    }



    @FXML
    private void limpiar(){

        txtCodigo.clear();
        txtPaciente.clear();
        txtCedula.clear();
        txtTelefono.clear();
        txtHora.clear();
        txtMotivo.clear();

        dpFecha.setValue(null);
    }



    @FXML
    private void guardar(){

        try{

            ArchivoCitas.guardar(lista);

        }catch(IOException e){

            error("Error al guardar");
        }

    }



    @FXML
    private void cargar(){

        try{

            lista.clear();
            lista.addAll(ArchivoCitas.cargar());

        }catch(IOException e){

            error("Error al cargar");
        }

    }



    private void error(String m){

        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(m);
        a.show();

    }

}