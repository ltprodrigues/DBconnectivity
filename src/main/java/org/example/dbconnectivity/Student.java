package org.example.dbconnectivity;
//Model to interact with tableView live

import javafx.beans.property.*;

public class Student {

    private final IntegerProperty id;
    private final StringProperty name;
    private final DoubleProperty mark;


    //getter for valuyes
    public int getId() {
        return id.get();
    }


    //getter for properties (Required by TableView)
    public IntegerProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public double getMark() {
        return mark.get();
    }

    public DoubleProperty markProperty() {
        return mark;
    }

    public Student(int id, String name, double mark) {
        this.id = new SimpleIntegerProperty(id) ;
        this.name = new SimpleStringProperty(name);
        this.mark = new SimpleDoubleProperty( mark);



    }
}


