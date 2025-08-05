/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author alysamiller
 */


// ExceptionTester.java
public class ExceptionTester {
    public static void main(String[] args) {
        try {
            throw new ExceptionA("ExceptionA occurred");
        } catch (ExceptionA e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            throw new ExceptionB("ExceptionB occurred");
        } catch (ExceptionA e) { // Catches ExceptionB because it is a subclass of ExceptionA
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            throw new ExceptionC("ExceptionC occurred");
        } catch (ExceptionA e) { // Catches ExceptionC because it is a subclass of ExceptionA
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
