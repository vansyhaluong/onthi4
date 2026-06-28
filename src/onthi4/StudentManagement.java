/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class StudentManagement {

    List<Student> list = new ArrayList();

    public List<Student> getList() {
        return list;
    }

    public void setList(List<Student> list) {
        this.list = list;
    }

    public void addStudent(Student st) {
        list.add(st);
    }

    public Student getStudentById(String id) {
        return list.stream().filter(x -> x.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public boolean deleteStudent(String id) {
        return list.removeIf(x -> x.getId() == id);
    }

    public void update(Student st) {
        var item = getStudentById(st.getId());
        if (item != null) {
            item.setName(st.getName());
            item.setNamSinh(st.getNamSinh());
        }
    }

    public void sapXeTheoTuoi() {
        list.sort(Comparator.comparing(Student::tinhTuoi).thenComparing(Student::getName));
    }

    public void ghiFile(String fileName) {
        File f = new File(fileName);
        try {
            FileWriter wr = new FileWriter(f);
            for (var i : list) {
                wr.write(
                        i.getId() + ","
                        + i.getName() + ","
                        + i.getNamSinh() + ","+"\n"
                );
            }
            wr.close();
        } catch (IOException ex) {
            throw new RuntimeException("Lỗi ghi file");
        }

    }
    public List<Student> docFile(String fileName){
        List<Student> ds=new ArrayList<>();
        try {
            BufferedReader br=new BufferedReader(new FileReader(fileName));
            String line;
            try {
                while((line=br.readLine())!=null){
                    String []arr=line.split(",");
                    ds.add(new Student(arr[0],arr[1],Integer.parseInt(arr[2])));
                }
            } catch (IOException ex) {
                throw new RuntimeException("lỗi đọc file");
            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException("lỗi không tìm thấy file");
        }
        return ds;
    }
    public Student getMax(){
        return list.stream().max(Comparator.comparing(Student::tinhTuoi)).orElse(null);
    }
    public List<Student> getListMax(){
        var max=list.stream().mapToInt(Student::tinhTuoi).max().orElse(0);
        return list.stream().filter(x->x.tinhTuoi()==max).toList();
    }
    public List<Student> search(String keyword){
        return list.stream().filter(x->x.getName().contains(keyword)).toList();
    }
}
