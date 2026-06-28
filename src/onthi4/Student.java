/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi4;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 *
 * @author admin
 */
public class Student {
    private String id,name;
    private int namSinh;

    public Student(String id, String name, int namSinh) {
        if(namSinh<0){
            throw new IllegalArgumentException("năm sinh phải lớn hơn 0");
        }
        if(name.isBlank()){
            throw new IllegalArgumentException("tên ko để trống");
        }
        this.id = id;
        this.name = name;
        this.namSinh = namSinh;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name=" + name + ", namSinh=" + namSinh + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.id);
        hash = 79 * hash + Objects.hashCode(this.name);
        hash = 79 * hash + this.namSinh;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Student other = (Student) obj;
        if (this.namSinh != other.namSinh) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }
    public int tinhTuoi(){
        int now=LocalDateTime.now().getYear();
        return now-namSinh;
    }
    
}
