/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package onthi4;

import java.util.ArrayList;
import java.util.List;
import org.junit.AfterClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author admin
 */
public class StudentManagementTest {
    
    public StudentManagementTest() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    @Test
    public void testConstructorTrue(){
        Student st=new Student("st001","thu",2006);
        assertEquals(2006,st.getNamSinh());
    }
   
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalse(){
        Student st=new Student("st001","",10);
    }

    
    @Test
    public void testAddStudent() {
        System.out.println("addStudent");
        Student st=new Student("st001","thu",2006);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        assertEquals(1, instance.getList().size());
    }

   
    @Test
    public void testGetStudentById() {
        System.out.println("getStudentById");
        String id = "st001";
        StudentManagement instance = new StudentManagement();
        Student expResult = new Student("st001","thu",2006);
        instance.addStudent(expResult);
        Student result = instance.getStudentById(id);
        assertEquals(expResult.toString(), result.toString());
        
    }

    
    @Test
    public void testDeleteStudent() {
        System.out.println("deleteStudent");
        String id = "st001";
        Student st=new Student("st001","thu",2006);
        Student st1=new Student("st002","luongw",2006);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        instance.addStudent(st1);
        boolean expResult = true;
        boolean result = instance.deleteStudent(id);
        assertEquals(expResult, result);
        
    }

    
    @Test
    public void testUpdate() {
        System.out.println("update");
        Student st=new Student("st001","thu",2006);
        Student st1=new Student("st001","luong",2000);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        
        instance.update(st1);
        assertEquals("luong",instance.getList().get(0).getName());
        assertEquals(2000,instance.getList().get(0).getNamSinh());
    }

    
    @Test
    public void testSapXeTheoTuoi() {
        System.out.println("sapXeTheoTuoi");
        Student st=new Student("st001","thu",1999);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        instance.addStudent(st1);
        instance.addStudent(st2);
        instance.sapXeTheoTuoi();
        assertEquals(st1, instance.getList().get(0));
        assertEquals(st, instance.getList().get(2));
        
    }


    
    @Test
    public void testDocFile() {
        System.out.println("docFile");
        String fileName = "sinhvien.txt";
        
        Student st=new Student("st001","thu",1999);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        instance.addStudent(st1);
        instance.addStudent(st2);
        List<Student> expResult = instance.getList();
        instance.ghiFile(fileName);
        List<Student> result = instance.docFile(fileName);
        assertEquals(expResult.toString(), result.toString());
        
    }

    
    @Test
    public void testGetMax() {
        System.out.println("getMax");
        Student st=new Student("st001","thu",1998);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);
        StudentManagement instance = new StudentManagement();
        instance.addStudent(st);
        instance.addStudent(st1);
        instance.addStudent(st2);
        Student expResult = st;
        Student result = instance.getMax();
        assertEquals(expResult, result);
       
    }

    
    @Test
    public void testGetListMax() {
        System.out.println("getListMax");
        StudentManagement instance = new StudentManagement();
        Student st=new Student("st001","thu",1999);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);       
        instance.addStudent(st);
        instance.addStudent(st1);
        instance.addStudent(st2);
        List<Student> expResult =new ArrayList<>();
        expResult.add(st);
        expResult.add(st2);
        List<Student> result = instance.getListMax();
        assertEquals(expResult, result);
        
    }

    
    @Test
    public void testSearch() {
        System.out.println("search");
        String keyword = "a";
        StudentManagement instance = new StudentManagement();
        Student st=new Student("st001","thuan",1999);
        Student st1=new Student("st002","luong",2000);
        Student st2=new Student("st003","an",1999);       
        instance.addStudent(st);
        instance.addStudent(st1);
        instance.addStudent(st2);
        List<Student> expResult =new ArrayList<>();
        expResult.add(st);
        expResult.add(st2);
        List<Student> result = instance.search(keyword);
        assertEquals(expResult.toString(), result.toString());
        
    }
    
}
