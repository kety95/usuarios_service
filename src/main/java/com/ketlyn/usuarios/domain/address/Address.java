package com.ketlyn.usuarios.domain.address;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ketlyn.usuarios.domain.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity(name = "address")
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cep;
    private String street;
    private String houseNumber;
    private String state;
    private String city;
    private String neighborhood;
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties("addresses")
    private User user;

    public Address() {
    }

    public Address(Long id, String cep, String street, String houseNumber, String state, String city, String neighborhood, User user) {
        this.id = id;
        this.cep = cep;
        this.street = street;
        this.houseNumber = houseNumber;
        this.state = state;
        this.city = city;
        this.neighborhood = neighborhood;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getCep() {
        return cep;
    }

    public String getStreet() {
        return street;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public String getNeighborhood() {
        return neighborhood;
    }
    
    public User getUser() {
        return user;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public void setUser(User user) {
        this.user = user;
    }
}