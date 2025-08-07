/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Angka_prima {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.println("Masukan Angka ; ");
    int b = in.nextInt();
    
    if (b==2){
    System.out.println("Ya");
    }else if (b==3){
    System.out.println("Ya");
    }else if (b==5){
    System.out.println("Ya");
    }else if (b%2 == 0){
    System.out.println("Tidak");
    }else if (b%3==0){
    System.out.println("Tidak");
    }else if (b%5 ==0){
    System.out.println("Tidak");
    }else {
    System.out.println("Ya");
    }
    }
}
