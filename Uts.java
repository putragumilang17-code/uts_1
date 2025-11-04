/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uts;
import java.util.Scanner;
/**
 *
 * @author LENOVO
 */
public class Uts {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   


    
        Scanner Scanner = new Scanner(System.in);

        
        System.out.print("Masukkan kalimat :saya suka makan ");
        String kalimat = Scanner.nextLine();

        // Input huruf yang dicari
        System.out.print("Masukkan huruf yang ingin dicari :a ");
        char hurufCari = Scanner.next().charAt(0);

        
        int jumlah = 0;
        for (int i = 0; i < kalimat.length(); i++) {
            if (Character.toLowerCase(kalimat.charAt(i)) == Character.toLowerCase(hurufCari)) {
                jumlah++;
            }
        }

        System.out.println("Huruf '" + hurufCari + "' muncul sebanyak " + jumlah + " kali.");
        
        Scanner.close();
    }
}

    
    

