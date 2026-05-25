/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas3_alprout;
 /*************** TUGAS 3 ALGORTIMA DAN PEMROGRAMAN UT **********************
 * 
 Nama 		: Roy Andayana
NIM		: 054713381
Semester		: 4
Program Studi	: Sistem Informasi
Matakuliah		: Algoritma dan Pemrograman
Kelas		: 247
Tutor		: Erliza Yubarda
 */
 import java.util.Scanner;
public class Tugas3_AlproUT {

    public static void main(String[] args) {
        // TODO code application logic here
        
        char golKaryawan;
             double gajiKaryawan=0;
             
             int jamLembur;
             double PersenLembur = 0;
             double bonusLembur=0;
         
             double gajiTotal= 0;
             
        // Array Golongan Karyawan
             double [ ] golongan = new double [3];
             golongan [0] = 5000000;
             golongan [1] = 6500000;
             golongan [2] = 9500000;
        
       //Konstruktor gaji pokok
        System.out.println("Hitung Pendapatan Anda :");
        System.out.println("=================");
        
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Golongan Karyawan Anda (A/B/C) :");
         golKaryawan = input.next().charAt(0);
         
         // konstruktor if
         if  (golKaryawan == 'A') {
             gajiKaryawan = golongan [0];
             }
         else if (golKaryawan == 'B') {
             gajiKaryawan = golongan [1];
              }
         else if (golKaryawan == 'C') {
             gajiKaryawan = golongan [2];
              }
         else {
             System.out.println("data tidak Valid");
         }
         
         // Array persen lembur
        double []Lembur = new double[5];
        Lembur[0] = 0.3;
        Lembur[1] = 0.32;
        Lembur[2] = 0.34;
        Lembur[3] = 0.36;
        Lembur[4] = 0.38;
        
        System.out.println("Masukkan Jam Lembur Anda (1/2/3/4/5) :");
         jamLembur = input.nextInt();
         
         //konstruktor persen lembur
         if (jamLembur == 1) {
             PersenLembur =  Lembur [0];
             
            }
        else  if (jamLembur == 2) {
             PersenLembur =  Lembur [1];
            }
        else  if (jamLembur == 3) {
             PersenLembur =  Lembur [2];
            }
        else  if (jamLembur == 4) {
             PersenLembur =  Lembur [3];
           }
        else  if (jamLembur == 5) {
             PersenLembur =  Lembur [4];
            }
        else {
             System.out.println("Anda Tidak lembur");
            }
         
         //perhitungan gaji total:
        bonusLembur = PersenLembur * gajiKaryawan;
        gajiTotal = gajiKaryawan + bonusLembur;
        
        System.out.println("pendapatan anda adalah  :         ");
        System.out.println("======================================");
        System.out.println("gaji pokok              = Rp " + gajiKaryawan );
        System.out.println("Bonus lembur            = Rp " + bonusLembur );
        System.out.println("Total pendapatan anda   = Rp " + gajiTotal);
        System.out.println("======================================");
        
         }
  }
    

