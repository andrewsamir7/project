/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication24;

/**
 *
 * @author Andrew
 */
public abstract class Person {

    protected String name;
    protected int age;
    protected int id;
    protected String nationality;

    public Person() {
    }

    public Person(int age, int id) {
        this.age = age;
        this.id = id;
    }

    public Person(String name, String nationality, int id, int age) {
        this.name = name;
        this.nationality = nationality;
        this.id = id;
        this.age = age;
    }

    public void set_name(String name) {
        this.name = name;
    }

    public String get_name() {
        return name;
    }

    public void set_nationality(String nationality) {
        this.nationality = nationality;
    }

    public String get_nationality() {
        return nationality;
    }

    public void set_id(int id) {
        this.id = id;
    }

    public int get_id() {
        return id;
    }

    public void set_age(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Sorry, invalid age");
        }
    }

    public int get_age() {
        return age;
    }

    public abstract void print_info();

    
    public String toString() {
        return "ID: " + id +", Name: " + name +", Age: " + age +", Nationality: " + nationality;
    }
}