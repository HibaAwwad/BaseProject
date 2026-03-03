package application;

//import com.almasb.fxgl.net.Connection;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import javafx.util.converter.IntegerStringConverter;
import java.sql.*;
import java.util.ArrayList;
import java.util.Properties;


public class Main2 extends Application {

    private ArrayList<Patient> data;
    private ObservableList<Patient> dataList;

    private String dbURL;
    private String dbUsername = "root";
    private String dbPassword = "Riham123@";
    private String URL = "127.0.0.1";
    private String port = "3306";
    private String dbName = "comp333_Database";
    private Connection con;

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage stage) {
        data = new ArrayList<>();

        try {
            getData();
            dataList = FXCollections.observableArrayList(data);

            tableView(stage);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void tableView(Stage stage) {
        TableView<Patient> myDataTable = new TableView<>();

        Scene scene = new Scene(new Group());
        stage.setTitle("Patient Table");
        stage.setWidth(550);
        stage.setHeight(350);

        Label label = new Label("Patient Table");
        label.setFont(new Font("Arial", 20));
        label.setTextFill(Color.BLUE);

        myDataTable.setEditable(true);
        myDataTable.setMaxHeight(200);
        myDataTable.setMaxWidth(460);

        TableColumn<Patient, Integer> PIDCol = new TableColumn<>("patientIDNumber");
        PIDCol.setMinWidth(50);
        PIDCol.setCellValueFactory(new PropertyValueFactory<>("patientIDNumber"));

        TableColumn<Patient, String> PnameCol = new TableColumn<>("Name");
        PnameCol.setMinWidth(100);
        PnameCol.setCellValueFactory(new PropertyValueFactory<>("Pname"));
        PnameCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        PnameCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPatientNames(t.getNewValue());
            updatePname(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, String> genderCol = new TableColumn<>("Gender");
        genderCol.setMinWidth(100);
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));
        genderCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        genderCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPatientGender(t.getNewValue());
            updateGender(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, String> AddressCol = new TableColumn<>("Address");
        AddressCol.setMinWidth(100);
        AddressCol.setCellValueFactory(new PropertyValueFactory<>("Address"));
        AddressCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        AddressCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPatientAddress(t.getNewValue());
            updateBloodType(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, String> phoneNumberCol = new TableColumn<>("Phone Number");
        phoneNumberCol.setMinWidth(100);
        phoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        phoneNumberCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPhoneNumberOREmail(t.getNewValue());
            updatePhoneNumber(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, String> patientDateOfBirthCol = new TableColumn<>("patientDateOfBirth");
        patientDateOfBirthCol.setMinWidth(100);
        patientDateOfBirthCol.setCellValueFactory(new PropertyValueFactory<>("patientDateOfBirth"));
        patientDateOfBirthCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        patientDateOfBirthCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPatientDateOfBirth(t.getNewValue());
            updatepatientDateOfBirthCol(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, String> medicalHistoryCol = new TableColumn<>("medicalHistory");
        medicalHistoryCol.setMinWidth(100);
        medicalHistoryCol.setCellValueFactory(new PropertyValueFactory<>("medicalHistory"));
        medicalHistoryCol.setCellFactory(TextFieldTableCell.<Patient>forTableColumn());
        medicalHistoryCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, String> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setMedicalHistory(t.getNewValue());
            updatemedicalHistory(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        TableColumn<Patient, Integer> patientWeightCol = new TableColumn<>("patientWeight");
        patientWeightCol.setMinWidth(100);
        patientWeightCol.setCellValueFactory(new PropertyValueFactory<>("patientWeight"));
        patientWeightCol.setCellFactory(TextFieldTableCell.<Patient, Integer>forTableColumn(new IntegerStringConverter()));
        patientWeightCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, Integer> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setPatientWeight(t.getNewValue());
            updatepatientWeight(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });


        TableColumn<Patient, Integer> doctorIDNumberCol = new TableColumn<>("doctorIDNumber");
        doctorIDNumberCol.setMinWidth(100);
        doctorIDNumberCol.setCellValueFactory(new PropertyValueFactory<>("doctorIDNumber"));
        doctorIDNumberCol.setCellFactory(TextFieldTableCell.<Patient, Integer>forTableColumn(new IntegerStringConverter()));
        doctorIDNumberCol.setOnEditCommit((TableColumn.CellEditEvent<Patient, Integer> t) -> {
            ((Patient) t.getTableView().getItems().get(t.getTablePosition().getRow())).setDoctorIDNumber(t.getNewValue());
            updatedoctorIDNumber(t.getRowValue().getPatientIDNumber(), t.getNewValue());
        });

        myDataTable.setItems(dataList);
        myDataTable.getColumns().addAll(PIDCol, PnameCol, AddressCol, patientDateOfBirthCol, genderCol, phoneNumberCol, medicalHistoryCol, patientWeightCol, doctorIDNumberCol);


        final TextField adddoctorIDNumber = new TextField();
        adddoctorIDNumber.setPromptText("doctor ID Number");
        adddoctorIDNumber.setMaxWidth(doctorIDNumberCol.getPrefWidth());


        final TextField addpatientWeight = new TextField();
        addpatientWeight.setPromptText("patient Weight");
        addpatientWeight.setMaxWidth(patientWeightCol.getPrefWidth());

        final TextField addmedicalHistory = new TextField();
        addmedicalHistory.setPromptText("medical History");
        addmedicalHistory.setMaxWidth(medicalHistoryCol.getPrefWidth());

        final TextField addpatientDateOfBirth = new TextField();
        addpatientDateOfBirth.setPromptText("patient Date Of Birth");
        addpatientDateOfBirth.setMaxWidth(patientDateOfBirthCol.getPrefWidth());

        final TextField addpatientIDNumber = new TextField();
        addpatientIDNumber.setPromptText("patientIDNumber");
        addpatientIDNumber.setMaxWidth(PIDCol.getPrefWidth());

        final TextField addpatientNames = new TextField();
        addpatientNames.setMaxWidth(PnameCol.getPrefWidth());
        addpatientNames.setPromptText("Name");

        final TextField addGender = new TextField();
        addGender.setMaxWidth(genderCol.getPrefWidth());
        addGender.setPromptText("Gender");

        final TextField addPatientAddress = new TextField();
        addPatientAddress.setMaxWidth(AddressCol.getPrefWidth());
        addPatientAddress.setPromptText("PatientAddress");

        final TextField addphoneNumberOREmail = new TextField();
        addphoneNumberOREmail.setMaxWidth(phoneNumberCol.getPrefWidth());
        addphoneNumberOREmail.setPromptText("Phone NumberOREmail");


        final Button addButton = new Button("Add");

        addButton.setOnAction((ActionEvent e) -> {
        	Patient patient = new Patient(
                    Integer.parseInt(addpatientIDNumber.getText()),
                    addpatientNames.getText(),
                    addPatientAddress.getText(),
                    addpatientDateOfBirth.getText(),
                    addGender.getText(),
                    addphoneNumberOREmail.getText(),
                    addmedicalHistory.getText(),
                    Integer.parseInt(addpatientWeight.getText()),
                    Integer.parseInt(adddoctorIDNumber.getText())
            );
            dataList.add(patient);
            insertData(patient);
            addpatientIDNumber.clear();
            addpatientNames.clear();
            addGender.clear();
            addPatientAddress.clear();
            addphoneNumberOREmail.clear();
            addpatientDateOfBirth.clear();
            addmedicalHistory.clear();
            addpatientWeight.clear();
            adddoctorIDNumber.clear();

        });

        final HBox hb = new HBox();
        final Button deleteButton = new Button("Delete");
        deleteButton.setOnAction((ActionEvent e) -> {
            System.out.println("Delete button clicked");
            ObservableList<Patient> selectedRows = myDataTable.getSelectionModel().getSelectedItems();
            ArrayList<Patient> rows = new ArrayList<>(selectedRows);
            rows.forEach(row -> {
                System.out.println("Deleting: " + row.getPatientIDNumber());
                myDataTable.getItems().remove(row);
                deleteRow(row);
            });
        });


        final Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction((ActionEvent e) -> {
            System.out.println("Refresh button clicked");
            try {
                data.clear();
                getData();
                myDataTable.setItems(FXCollections.observableArrayList(data));
                myDataTable.refresh();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        final Button clearButton = new Button("Clear All");
        clearButton.setOnAction((ActionEvent e) -> {
            showDialog(stage, Modality.NONE, myDataTable);
        });

        hb.getChildren().addAll(addpatientIDNumber, addpatientNames, addGender, addPatientAddress, addphoneNumberOREmail, addpatientDateOfBirth, addmedicalHistory, addpatientWeight, adddoctorIDNumber, addButton, deleteButton);
        hb.setSpacing(3);

        final HBox hb2 = new HBox();
        hb2.getChildren().addAll(clearButton, refreshButton);
        hb2.setAlignment(Pos.CENTER_RIGHT);
        hb2.setSpacing(3);

        final VBox vbox = new VBox();
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        vbox.setAlignment(Pos.CENTER);

        vbox.getChildren().addAll(label, myDataTable, hb, hb2);
        ((Group) scene.getRoot()).getChildren().addAll(vbox);
        stage.setScene(scene);
    }

    private void updatedoctorIDNumber(int patientIDNumber, Integer newValue) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET doctorIDNumber = " + newValue + " WHERE patientIDNumber = " + patientIDNumber);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updatepatientWeight(int patientIDNumber, Integer newValue) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET patientWeight = " + newValue + " WHERE patientIDNumber = " + patientIDNumber);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updatemedicalHistory(int patientIDNumber, String newValue) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET medicalHistory = '" + newValue + "' WHERE patientIDNumber = " + patientIDNumber);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updatepatientDateOfBirthCol(int patientIDNumber, String newValue) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET patientDateOfBirth = '" + newValue + "' WHERE patientIDNumber = " + patientIDNumber);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


	private void insertData(Patient patient) {
        try {
            connectDB();
            ExecuteStatement("INSERT INTO Patients ( patientIDNumber,PatientNames, PatientAddress, PatientDateOfBirth, PatientGender, PhoneNumberOREmail, MedicalHistory, PatientWeight, DoctorIDNumber) VALUES (" +
                    patient.getPatientIDNumber() + ", '" + patient.getPatientNames() + "', '" + patient.getPatientAddress() + "', '" + patient.getPatientDateOfBirth() + "', '" + patient.getPatientGender() + "', '" + patient.getPhoneNumberOREmail()
                    + "', '" + patient.getMedicalHistory() + "', '" + patient.getPatientWeight() + "', '" + patient.getDoctorIDNumber() + "')");
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void getData() throws SQLException, ClassNotFoundException {
        connectDB();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Patients");

        while (rs.next()) {
            int patientIDNumber = rs.getInt("patientIDNumber");
            String patientNames = rs.getString("patientNames");
            String patientAddress = rs.getString("patientAddress");
            String patientDateOfBirth = rs.getString("patientDateOfBirth");
            String patientGender = rs.getString("patientGender");
            String phoneNumberOREmail = rs.getString("phoneNumberOREmail");
            String medicalHistory = rs.getString("medicalHistory");
            int patientWeight = rs.getInt("patientWeight");
            int doctorIDNumber = rs.getInt("doctorIDNumber");


            data.add(new Patient(patientIDNumber, patientNames, patientAddress, patientDateOfBirth, patientGender, phoneNumberOREmail, medicalHistory, patientWeight, doctorIDNumber));
        }

        rs.close();
        stmt.close();
        con.close();
    }

    private void connectDB() throws ClassNotFoundException, SQLException {
        dbURL = "jdbc:mysql://" + URL + ":" + port + "/" + dbName + "?verifyServerCertificate=false";
        Properties p = new Properties();
        p.setProperty("user", dbUsername);
        p.setProperty("password", dbPassword);
        p.setProperty("useSSL", "false");
        p.setProperty("autoReconnect", "true");
        Class.forName("com.mysql.jdbc.Driver");
        con = DriverManager.getConnection(dbURL, p);
    }

    private void ExecuteStatement(String SQL) throws SQLException {
        try {
            Statement stmt = con.createStatement();
            stmt.executeUpdate(SQL);
            stmt.close();
        } catch (SQLException s) {
            s.printStackTrace();
        }
    }

    private void updatePname(int PID, String Pname) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET Pname = '" + Pname + "' WHERE PID = " + PID);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updateGender(int PID, String gender) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET Gender = '" + gender + "' WHERE PID = " + PID);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updateBloodType(int PID, String bloodType) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET BloodType = '" + bloodType + "' WHERE PID = " + PID);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updatePhoneNumber(int PID, String phoneNumber) {
        try {
            connectDB();
            ExecuteStatement("UPDATE Patients SET PhoneNumber = '" + phoneNumber + "' WHERE PID = " + PID);
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void deleteRow(Patient patient) {
        try {
            connectDB();
            ExecuteStatement("DELETE FROM Patients WHERE PID = " + patient.getPatientIDNumber());
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void deleteAllRecords() {
        try {
            connectDB();
            ExecuteStatement("DELETE FROM Patients");
            con.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void showDialog(Window owner, Modality modality, TableView<Patient> table) {
        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(modality);

        Label confirmLabel = new Label("Are you sure you want to delete all records?");
        confirmLabel.setFont(new Font("Arial", 14));

        Button yesButton = new Button("Yes");
        yesButton.setOnAction(e -> {
            table.getItems().clear();
            deleteAllRecords();
            stage.close();
        });

        Button noButton = new Button("No");
        noButton.setOnAction(e -> stage.close());

        HBox buttonBox = new HBox(10, yesButton, noButton);
        buttonBox.setAlignment(Pos.CENTER);

        VBox vbox = new VBox(20, confirmLabel, buttonBox);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Confirmation");
        stage.showAndWait();
    }
}