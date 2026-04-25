/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.IOException;
/**
 *
 * @author abdulsamie Mohammed
 */import java.util.*;
public class Main {
    public static void main(String args[]) throws IOException{
      
        Scanner scanner = new Scanner(System.in);
       System.out.println("Do you want to set a PIN (yes/no");
        String setPin = scanner.nextLine();
        Menu menu;
        if(setPin.equalsIgnoreCase("yes")){
            System.out.println("Entr PIN");
             String pin = scanner.nextLine();
             menu = new Menu(pin);
             
        }
        else{
          menu = new Menu("");
        }
        menu.loadContacts();
           while (true){  
      menu.checkLocke();
       menu.showMenu();
      menu.handelChoice();
      menu.resteTimer();
}
}
}