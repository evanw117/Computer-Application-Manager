package ie.atu.ComputerManager;

import java.io.Serializable;

public class Computer implements Serializable {

    // Adding serialVersionUID for serialization compatibility
    private static final long serialVersionUID = 1L;

    // Static variable to keep track of the number of computers
    public static int numberOfComputers = 0;

    // instance variables
    String MacAddress;
    int age;
    boolean isWorking;

    // Constructor
    public Computer(String MacAddress, int age, boolean isWorking) {
        this.MacAddress = MacAddress;
        this.age = age;
        this.isWorking = isWorking;
        numberOfComputers++;
    }

    // Getters and setters
    public String getMacAddress() {
        return MacAddress;
    }

    public void setMacAddress(String MacAddress) {
        this.MacAddress = MacAddress;
    }

    public int getage() {
        return age;
    }

    public void setage(int age) {
        this.age = age;
    }

    public boolean getisWorking() {
        return isWorking;
    }

    public void setisWorking(boolean isWorking) {
        this.isWorking = isWorking;
    }

    // toString method
    public String toString() {
        return "Computer{" +
                "MacAddress = " + MacAddress + '\'' +
                ", age= " + age +
                ", isWorking=" + isWorking +
                "}";
    }
    public int getAge() { // Fixed method name
        return age;
    }
    
    public void setAge(int age) { // Fixed setter name
        this.age = age;
    }
    
    public boolean getIsWorking() { // Fixed method name
        return isWorking;
    }
    
    public void setIsWorking(boolean isWorking) { // Fixed setter name
        this.isWorking = isWorking;
    }

}
