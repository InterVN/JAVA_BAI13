/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class BAI13 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int diem = 0;
            
            while (true) {
                System.out.print("nhap diem (0-10): ");
                diem = scanner.nextInt();
                
                if (diem >= 0 && diem <= 10) {
                    break;
                }
                
                System.out.println("diem phai tu 0 den 10");
            }
            
            System.out.println("diem da nhap: " + diem);
        }
    }
}
    

