/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abdulsamie Mohammed
 */
import java.io.IOException;
import java.util.*;
public class Menu {
 private final ContactList c1;
 private final PIN pin;
 private final Scanner scanner;
 public Menu(String setPIN){
    c1 = new ContactList();
    pin = new PIN(setPIN);
    scanner = new Scanner(System.in);
}
 public boolean isLocked(){
     return pin.isLocked();
     
 }
 public boolean validatePin(String enterdPin){
     return pin.validatePin(enterdPin);
 }
 public void resteTimer(){
     pin.resteTimer();
 }
 public void loadContacts() throws IOException{
     c1.loadFromCSV();
 }
 public void checkLocke() throws IOException{
        if(isLocked()){
            while(true){
                System.out.println("App Locked Enter your PIN");
                String enteredPIN = scanner.nextLine();
                if(validatePin(enteredPIN)){
                   resteTimer();
                   break;
                  
                }
             System.out.println("Wrong PIN! try again.");
    }
   }
 }
 public void showMenu(){
     System.out.println("====Contact Book====");
     System.out.println("1: Add Contact");
     System.out.println("2: Delete Contact");
     System.out.println("3: Search Contact");
     System.out.println("4: Sort Contacts ");
     System.out.println("5: Display All   ");
     System.out.println("6: Exit ");
     System.out.println("Enter your choice");
     
     
 }
 public void handelChoice() throws IOException{
    
     try{
    
      int choice = scanner.nextInt();
     scanner.nextLine();
    
      switch(choice){
        case 1 -> {
            System.out.println("Add Name, Phone, Email");
            System.out.println("Enter Name");
            String Name = scanner.nextLine();
           // scanner.nextLine();
            System.out.println("Enter phone(or press Enter to Skep)");
            String phone = scanner.nextLine();
             System.out.println("Enter Email(or press Enter to Skep)");
            String Email = scanner.nextLine();
            
            if(phone.isEmpty()&& Email.isEmpty()){
                System.out.println(c1.addContact(Name));
                 c1.saveToCSV();
            }
            else if(Email.isEmpty()){
                System.out.println(c1.addContact(Name, phone));
                c1.saveToCSV();
            }
            else{
                 System.out.println(c1.addContact(Name, phone, Email));
                 c1.saveToCSV();
            }
            
           
         }
            case 2 -> {
                System.out.println("Enter the name of the Contact to delete");
               String  deName = scanner.nextLine();
              System.out.println( c1.deleteContact(deName));
               c1.saveToCSV();
            }        
            case 3 -> {
                 System.out.println("Enter name to search");
                String searchName = scanner.nextLine();
                System.out.println(c1.searchContact(searchName));
      }
     
            case  4 -> {
                System.out.println("your Contacts sorting form A to Z....");
                System.out.println(c1.sortContact());
            }
            case 5 -> {
                 c1.displayAll();
            }
            case 6 -> {
                System.out.println("Goodbye");
                System.exit(0);
            }
            default -> System.out.println("Invalid Cohice! Please enter form 1 to 6");
      }
     } catch (InputMismatchException e){
              scanner.nextLine();
              System.out.println("Invalid input please Inter a number");
    
    }
 }
}


      
 
     
 
 
 
    

