package Main;

import java.io.Serializable;

public class Players implements Serializable{
    private String name;
    private String Country;
    private int Age;
    private double Height;
    private String Club;
    private String Position;
    private int Number;
    private int WeeklySalary;
    public String getName() {
        return name;
    }
    public String getCountry() {
        return Country;
    }
    public int getAge() {
        return Age;
    }
    public double getHeight() {
        return Height;
    }
    public String getClub() {
        return Club;
    }
    public String getPosition() {
        return Position;
    }
    public int getNumber() {
        return Number;
    }
    public int getSalary() {
        return WeeklySalary;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCountry(String country) {
        Country = country;
    }
    public void setAge(int age) {
        Age = age;
    }
    public void setHeight(double height) {
        Height = height;
    }
    public void setClub(String club) {
        Club = club;
    }
    public void setPosition(String position) {
        Position = position;
    }
    public void setNumber(int number) {
        Number = number;
    }
    public void setSalary(int salary) {
        WeeklySalary = salary;
    }
    public Players()
    {

    }
    public Players(String name,String Country,int Age,double Height,String Club,String Position,int Number,int WeeklySalary)
    {
        this.name=name;
        this.Country=Country;
        this.Age=Age;
        this.Height=Height;
        this.Club=Club;
        this.Position=Position;
        this.Number=Number;
        this.WeeklySalary=WeeklySalary;
    }
    public String toString()
    {
        if(Number>=0)
        return "Name: " + name + ", Country: " + Country + ", Age: " + Age + ", Height: " + Height + "m, Club: " + Club + ", Position: " + Position + ",Jersey Number: " + Number + ", Weekly Salary: " + WeeklySalary +"\n";
        else
        return "Name: " + name + ", Country: " + Country + ", Age: " + Age + ", Height: " + Height + "m, Club: " + Club + ", Position: " + Position + ", Weekly Salary: " + WeeklySalary +"\n";
    }
}
