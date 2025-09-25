/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programa02;
import java.util.Scanner;
/**
 * @author MICHAEL MAX CUSIHUAMAN CRUZ
 */
public class Programa02 {
    public static void main(String[] args) {
        String empleado;
        double ht,th,sb,d,sn;
        Scanner lectura=new Scanner(System.in);
        
        System.out.println("Nombre de empleado: ");
        empleado=lectura.next();
        System.out.println("Horas trabajadas: ");
        ht=lectura.nextDouble();
        System.out.println("Tarifas por hora: ");
        th=lectura.nextDouble();
        
        //Proceso de datos
        sb=ht*th;
        d=sb*0.13;
        sn=sb-d;
        
        System.out.println("El sueldo bruto del empleado es: "+sb);
        System.out.println("El descuento del empleado es: "+d);
        System.out.println("El sueldo neto del empleado es: "+sn);
    }
    
}
