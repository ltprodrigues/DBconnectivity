package org.example.dbconnectivity;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class StudentDBApp extends Application {


    static String URL = "jdbc:sqlite:collegeStudents.db";

    //UI components
    TableView<Student> table = new TableView<>();
    TextField nameField = new TextField();
    TextField gradeField = new TextField();
    Button addButton = new Button("Add");
    Button deleteButton = new Button("Delete");

    private ObservableList<Student> data = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) throws IOException {


        initialDB();
        refreshData();

        //Table view set up

        TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Student, Double> gradeCol = new TableColumn<>("Grade");
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("grade"));


        table.getColumns().addAll(idCol,nameCol,gradeCol);

        table.setItems(data);


        //--------------------------------------------------

        nameField.setPromptText("Student name");
        gradeField.setPromptText("Grade (0-100)");

        //--------------------------------------------------

        addButton.setOnAction(actionEvent -> addStudent());
        deleteButton.setOnAction(actionEvent -> deleteStudent());

        HBox inputBox = new HBox();
        inputBox.setPadding(new Insets(10));

        inputBox.getChildren().addAll(nameField,gradeField,addButton,deleteButton);
        inputBox.setSpacing(10);

        VBox root = new VBox();
        root.setPadding(new Insets(10));

        root.getChildren().addAll(table,inputBox);

        Scene scene = new Scene(root);
        stage.setTitle("Student Database");
        stage.setScene(scene);
        stage.show();
    }

    private void initialDB() {

        try{
        Connection connection = DriverManager.getConnection(URL);
        Statement stmt = connection.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS students(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "grade REAL)");
        stmt.close();
        connection.close();
            System.out.println("Table created successfully");
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void deleteStudent() {

        Student selectedStudent = table.getSelectionModel().getSelectedItem();
        if(selectedStudent != null){
            try(Connection con = DriverManager.getConnection(URL)){
                PreparedStatement stmt = con.prepareStatement("DELETE FROM students WHERE id = ?");
                stmt.setInt(1, selectedStudent.getId());

                stmt.executeUpdate();
                System.out.println("Student deleted");
                refreshData();
            }catch(SQLException e){
                throw new RuntimeException(e);
            }
        }
    }

    private void addStudent() {

        try (Connection conn = DriverManager.getConnection(URL)) {
            String sqlQ = "INSERT INTO students(name, grade) VALUES(?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sqlQ);

            pstmt.setString(1, nameField.getText());
            pstmt.setDouble(2, Double.parseDouble(gradeField.getText()));

            pstmt.executeUpdate();


            nameField.clear();
            gradeField.clear();
            System.out.println("Student added");
            refreshData();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

        private void refreshData(){

        data.clear();
        String sqlQ = "SELECT * FROM students";
            try {
                Connection connection = DriverManager.getConnection(URL);
                Statement statement = connection.createStatement();
                ResultSet rs = statement.executeQuery(sqlQ);
                while(rs.next()){
                    data.add(new Student(rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("grade")));
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
    }

