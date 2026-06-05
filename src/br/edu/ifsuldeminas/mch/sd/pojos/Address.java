package br.edu.ifsuldeminas.mch.sd.pojos;

import java.io.Serializable;

public class Address implements Serializable {

    private static final long serialVersionUID = 1L;

    private String patio;
    private int number;
    private String neighborhood;
    private String zipCode;
    private String city;
    private String state;

    public Address() {}

    public Address(String patio, int number,
                   String neighborhood, String zipCode,
                   String city, String state) {
        this.patio = patio;
        this.number = number;
        this.neighborhood = neighborhood;
        this.zipCode = zipCode;
        this.city = city;
        this.state = state;
    }

    public String getPatio()        { return patio; }
    public int    getNumber()       { return number; }
    public String getNeighborhood() { return neighborhood; }
    public String getZipCode()      { return zipCode; }
    public String getCity()         { return city; }
    public String getState()        { return state; }

    public void setPatio(String patio)               { this.patio = patio; }
    public void setNumber(int number)                { this.number = number; }
    public void setNeighborhood(String neighborhood) { this.neighborhood = neighborhood; }
    public void setZipCode(String zipCode)           { this.zipCode = zipCode; }
    public void setCity(String city)                 { this.city = city; }
    public void setState(String state)               { this.state = state; }

    @Override
    public String toString() {
        return String.format("Endereço: %s, %d, %s, %s, %s - %s",
                patio, number, neighborhood, zipCode, city, state);
    }
}
