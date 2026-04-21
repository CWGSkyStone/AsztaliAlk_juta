package dev.skystone;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    public static List<Worker> readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());            
            return new ArrayList<>();
        }
    }
    private static List<Worker> tryReadFile() throws FileNotFoundException {
        List<Worker> workerList = new ArrayList<>();
        File file = new File("dolgozok.txt");
        
        try(Scanner sc = new Scanner(file);){            
            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] lineArray = line.split(";");
                
                Worker worker = new Worker();
                
                worker.setId(Integer.parseInt(lineArray[0]));
                worker.setName(lineArray[1]);
                worker.setMothersName(lineArray[2]);
                worker.setCity(lineArray[3]);
                worker.setAddress(lineArray[4]);
                worker.setSalary(Double.parseDouble(lineArray[5]));
                worker.setBonus(Double.parseDouble(lineArray[6]));
                worker.setHireDate(LocalDate.parse(lineArray[7]));
                worker.setBirthDate(LocalDate.parse(lineArray[8]));
                worker.setBirthPlace(lineArray[9]);
                
                workerList.add(worker);
            }
            
        }
        return workerList;
    }
}