/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abdulsamie Mohammed
 */
public class Contact implements Sortable {
    private String phone;
    private String email;
    private String name;
    public Contact(String name , String phone, String email){
          this.name = name ;
          this.phone = phone;
          this.email = email;
          
        
        
    }
    public void setName(String name){
              this.name = name;
          }
    public String getName(){
        return name;
    } 
    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return email;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public String getPhone(){
        return phone;
    }
    @Override
    public int compareTo(Contact c){
        int compare = this.name.compareTo(c.getName());
       return compare;
       
    }

    @Override
    public String toString() {
        return "Contact{" + "name=" + name + ", phone=" + phone + ", email=" + email + '}';
    }
 
}
