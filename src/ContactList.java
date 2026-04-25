/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abdulsamie Mohammed
 */import java.io.*;
 
import java.util.*;
public class ContactList implements Sortable{
    private final HashMap<String,Contact> contactList = new HashMap<>();
    
    public String addContact(String name){
        Contact  newContact = new Contact(name,"","");
        contactList.put(name, newContact);
        return "Contact added succssfully";
}
    public String addContact(String name,String phone ){
         Contact newContact = new Contact(name,phone,"");
         contactList.put(name, newContact);
         return "Contact added successfully";
    }
    public String addContact(String name ,String phone,String email){
        Contact newContact = new Contact(name,phone,email);
        contactList.put(name, newContact);
        return "Contact added succesfully";
    }
    public String deleteContact(String name){
       if( contactList.containsKey(name)){
        contactList.remove(name);
        return "Contact"+name+" has removed";
    }
       return "not found";
    }
    public String searchContact(String name){
        if(contactList.containsKey(name)){
            return contactList.get(name).toString();
        }
        return "not found";
    }
    public void displayAll(){
        for(Contact s:contactList.values()){
            System.out.println(s);
        }
    }
    public List<Contact> sortContact(){
        List<Contact> list = new ArrayList<>(contactList.values());
            for (int k=0;k<list.size();k++){
                for (int j=0;j<list.size()-k-1;j++){
                   if(list.get(j).compareTo(list.get(j+1))>0){
                     Collections.swap(list, j, j+1);
                }
            }
                   
                
            
    }
            return list;
}
    public List<Contact> selctionSort(){
        List<Contact> list = new ArrayList<>(contactList.values());
        int minIndex = 0;
        for(int k=0;k<list.size();k++){
            minIndex = k;
            for(int j=k+1;j<list.size();j++){
            if(list.get(j).compareTo(list.get(minIndex))<0){
                minIndex = j;
            }
            
        }
           
            Collections.swap(list,k,minIndex);
        }
        return list;
    
    }
    public void saveToCSV() throws IOException{
    
        PrintWriter writer = new PrintWriter(new FileWriter("contacts.csv"));
        for(Contact c:contactList.values()){
            writer.println(c.getName()+","+c.getPhone()+","+c.getEmail());
                    }
        writer.close();

        
    }
    public void loadFromCSV()throws IOException{
     BufferedReader reader = new BufferedReader(new FileReader("contacts.csv"));
        String line;
        while((line=reader.readLine())!= null){
            if(line.trim().isEmpty())continue;
                
            
        String parts[] = line.split(",");
        if(parts.length<3)continue;
        Contact c = new Contact(parts[0],parts[1],parts[2]);
        contactList.put(parts[0],c);
       // contactList.clear();
    }
        reader.close();
    }
    @Override
    public int compareTo(Contact c) {
        return 44;
    }
}