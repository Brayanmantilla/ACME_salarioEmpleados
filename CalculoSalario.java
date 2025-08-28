/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACME;

import java.util.Scanner;

/**
 *
 * @author Oficina
 */
public class CalculoSalario {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Ingrese su nombre: ");
        String nombreEmpleado = input.nextLine();
        System.out.println("Ingrese su cedula: ");
        String cedulaEmpleado = input.nextLine();
        System.out.println("Ingrese su edad: ");
        int edadEmpleado =  input.nextInt();
        System.out.println("Ingrese su tipo de empleo: \n1.Auxiliar \n2.Profesional \n3.Subgerente \n4.Gerente ");
        int tipoEmpleo = input.nextInt();
        System.out.println("Ingrese el numero de horas trabajadas: ");
        int horatotales = input.nextInt();
        
        SalarioEmpleado s = new SalarioEmpleado(nombreEmpleado, cedulaEmpleado, edadEmpleado, tipoEmpleo, horatotales);
        
        System.out.println("El salario TOTAL del empleado es: $" + s.calculoSalario());
    }
}
