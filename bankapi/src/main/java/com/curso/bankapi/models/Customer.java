package com.curso.bankapi.models;


import jakarta.persistence.*;

@Entity @Table(name = "clientes")
public class Customer {


    //DONE: Propriedades
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer id;

    @Column(name = "nome")
    private String name;

    @Column
    private String cpf;


    //DONE: Construtores

    public Customer(String name, String cpf) {
        this.name = name;
        this.cpf = cpf;
    }

    public Customer() {
    }


    //DONE: Getters e Setters

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }



    //DONE: Sobrescrita de toString()


    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
