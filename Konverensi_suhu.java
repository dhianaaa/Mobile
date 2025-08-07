/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Konverensi_suhu {
    public static void main(String[] args){
    Scanner input =new Scanner(System.in);
    
    System.out.println("Masukan Angka ; ");
    int h = input.nextInt();
    double c = (h*9/5)+ 32 ;
    
    System.out.println(c);
}
}
