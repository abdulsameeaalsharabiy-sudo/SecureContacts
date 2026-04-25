/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abdulsamie Mohammed
 */
public class PIN {
    private  String pinCode;
    private long lastActive;
    public PIN(String pinCode){
        this.pinCode = pinCode;
        this.lastActive = System.currentTimeMillis();
}
    public void setPin(String pinCode){
        this.pinCode=Integer.toHexString(pinCode.hashCode());
    }
    public boolean validatePin(String pinCode){
     String encrypted = Integer.toHexString(pinCode.hashCode());
      
    return encrypted.equals(this.pinCode);
      
   
    }
    public void resteTimer(){
       this.lastActive =System.currentTimeMillis( );
    }
    public boolean isLocked(){
         long CurrentTime = System.currentTimeMillis();
        return CurrentTime-this.lastActive>120000;
    }
   
    
}