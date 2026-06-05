package br.edu.ifsuldeminas.mch.sd.pojos;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

public class Person implements Serializable {

    private static final long serialVersionUID = 1L;

    private String  name;
    private String  cpf;
    private Date    birthDay;
    private Address address;

    public Person() {}

    public Person(String name, String cpf, Date birthDay, Address address) {
        this.name     = name;
        this.cpf      = cpf;
        this.birthDay = birthDay;
        this.address  = address;
    }

    public String  getName()     { return name; }
    public String  getCpf()      { return cpf; }
    public Date    getBirthDay() { return birthDay; }
    public Address getAddress()  { return address; }

    public void setName(String name)         { this.name = name; }
    public void setCpf(String cpf)           { this.cpf = cpf; }
    public void setBirthDay(Date birthDay)   { this.birthDay = birthDay; }
    public void setAddress(Address address)  { this.address = address; }

    @Override
    public String toString() {
        return String.format("Nome: %s%nCPF: %s%nAniversário: %s",
                name, cpf, DateFormat.getDateInstance().format(birthDay));
    }
}
