// File: MainApp.java (Paket: com.university.main)
package com.university.main;

import com.university.model.Student;

public class MainApp {
    public static void main(String[] args) {

        Student[] students = {
            new Student("001", "Ali", 20, 3.8),
            new Student("002", "Alia", 22, 3.6),
            new Student("003", "Bella", 21, 3.9),
            new Student("004", "Cici", 23, 3.7),
            new Student("005", "Iwan", 20, 3.5)
        };

        System.out.println("=== Data Mahasiswa ===");
        for (Student student : students) {
            student.displayInfo();
        }
    }
}
