/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package onthi4;

/**
 *
 * @author admin
 */
public class Onthi4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        StudentManagement model=new StudentManagement();
        Student st=new Student("st001","thu",1999);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);
        model.addStudent(st);
        model.addStudent(st1);
        model.addStudent(st2);
        View view=new View();
        new Controller(model, view);
        view.setVisible(true);
    }
    
}
