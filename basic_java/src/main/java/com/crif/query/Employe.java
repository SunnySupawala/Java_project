package com.crif.query;

import java.util.Date;

public  class Employe implements Comparable{

     private  String id ;
     private  String name;

     private Date dob;
     private  String department;

    public Employe(String id, String name, Date dob) {
        this.id = id;
        this.name = name;
        this.dob = dob;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public int compareTo(Object o) {
        Employe emp = (Employe) o;
        return this.dob.compareTo(emp.getDob());
    }

    @Override
    public String toString() {
        return "Employe{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dob=" + dob +
                ", department='" + department + '\'' +
                '}';
    }
}
