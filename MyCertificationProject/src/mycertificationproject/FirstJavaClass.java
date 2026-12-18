/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycertificationproject;

/**
 *
 * @author Dell
 */
public class FirstJavaClass {
    String name;
    
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    
    FirstJavaClass(String name){
        setName(name);
    }
    { 
        System.out.println("hello Mello");
    }
}
