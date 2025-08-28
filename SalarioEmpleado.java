/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACME;

import com.sun.source.tree.SwitchExpressionTree;
import java.lang.classfile.instruction.SwitchCase;

/**
 *
 * @author Oficina
 */
public class SalarioEmpleado {
    private String nombre;
    private String cedula;
    private int edad;
    private int tipoEmpleado;
    private int horasTrabajadas;
    
    // Constructor
    
    public SalarioEmpleado(String nombre, String cedula, int edad, int tipoEmpleado, int horasTrabajadas){
        this.nombre=nombre;
        this.cedula=cedula;
        this.edad=edad;
        this.tipoEmpleado= tipoEmpleado;
        this.horasTrabajadas=horasTrabajadas;
    }
    
    // Metodos
    
    public double calculoSalario(){
        double salarioBruto = 0.0;
        double bono = 0.0;
        
        switch (tipoEmpleado) {
            case 1 -> {
                salarioBruto = horasTrabajadas*12187.50;
                System.out.println("El valor de la hora es de: $12.187,50");
                System.out.println("Su salario base es: $"+ salarioBruto);
            }
            case 2 -> {
                salarioBruto = horasTrabajadas*26595.74;
                System.out.println("El valor de la hora es de: $26.595,74");
                System.out.println("Su salario base es: $"+ salarioBruto);
            }
            case 3 -> {
                salarioBruto = horasTrabajadas*58024.17;
                System.out.println("El valor de la hora es de: $58.024,17");
                System.out.println("Su salario base es: $"+ salarioBruto);
            }
            case 4 -> {
                salarioBruto = horasTrabajadas*93750;
                System.out.println("El valor de la hora es de: $93.750");
                System.out.println("Su salario base es: $"+ salarioBruto);
            }
            default -> {
                System.out.println("Tipo de empleado inválido.");
                return 0;
            }
        }
        
        // Descuentos
        
        double descuentoSalud = salarioBruto*0.04;
        double salarioConDescuento= salarioBruto*0.08;
        double salarioNeto = salarioBruto - salarioConDescuento;
        
        System.out.println("El descuento en salud es de: $"+ descuentoSalud);
        System.out.println("El descuento en pensión es de: $"+ descuentoSalud);
        System.out.println("El salario Neto con descuentos es de: $"+ salarioNeto);
        
        // Condicion para el bono
        
        if(salarioBruto <= 2600000){
            bono += 300000;
            System.out.println("Usted tiene un bono de transporte de $300.000");
        }else{
            System.out.println("Usted NO tiene bono de transporte");
        }
        
        if(edad >= 50){
            bono += 100000;
            System.out.println("Usted tiene un bono ADICIONAL de $100.000");
        }else{
            System.out.println("Usted NO tiene bono ADICIONAL");
        }
        
        // Aplicación del bono 
        
        double salarioTotal = salarioNeto + bono;
        
        return salarioTotal;
    }
}
