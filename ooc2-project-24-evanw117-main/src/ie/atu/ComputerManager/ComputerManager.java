package ie.atu.ComputerManager;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ComputerManager {

    // instance variables
    private ArrayList<Computer> Computers;

    // Constructor
    public ComputerManager() {
        this.Computers = new ArrayList<>();
    }

    // Method to add a Computer
    public void addComputer(Computer Computer) {
        this.Computers.add(Computer);
    }

    // Method to add a Computer by id, age and isWorking
    public void addComputer(String MacAddress, int age, boolean isWorking) {
        Computer Computer = new Computer(MacAddress, age, isWorking);
        this.Computers.add(Computer);
    }

    // Method to delete a Computer by MacAddress
    public boolean deleteComputer(String MacAddress) {
        return this.Computers.removeIf(computer -> 
            computer.getMacAddress().trim().equalsIgnoreCase(MacAddress.trim()));
    }

    public int findTotalNumberOfComputers() {
        return this.Computers.size(); // Return the size of the ArrayList
    }

    // Method to search for a Computer by MacAddress
    public Optional<Computer> searchComputerByMacAddress(String macAddress) {
        return this.Computers.stream()
                .filter(computer -> computer.getMacAddress().equalsIgnoreCase(macAddress.trim()))
                .findFirst();
    }

    // Method to get all working computers using the Stream API
    public List<Computer> getWorkingComputers() {
        return this.Computers.stream()
                .filter(Computer::getIsWorking)
                .collect(Collectors.toList());
    }

    // Get computers sorted by age
    public List<Computer> getSortedComputersByAge() {
        return this.Computers.stream()
                .sorted((c1, c2) -> Integer.compare(c1.getAge(), c2.getAge()))
                .collect(Collectors.toList());
    }

    // Method to save the list of computers to a file (Serialization)
    public void saveComputersToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this.Computers); // Serialize the ArrayList of computers
        }
    }

    // Method to load the list of computers from a file (Deserialization)
    public void loadComputersFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            this.Computers = (ArrayList<Computer>) ois.readObject(); // Deserialize the ArrayList
    
        }
    }

    // Method to handle file loading with exception handling
    public void loadComputers(String filename) {
        try {
            loadComputersFromFile(filename);
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }
    }

    // Method to handle saving with exception handling
    public void saveComputers(String filename) {
        try {
            saveComputersToFile(filename);
        } catch (IOException e) {
            System.out.println("Error saving the file: " + e.getMessage());
        }
    }

}
