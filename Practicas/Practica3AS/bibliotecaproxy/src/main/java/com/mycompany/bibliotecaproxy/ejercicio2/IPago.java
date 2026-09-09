/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecaproxy.ejercicio2;

/**
 *
 * @author usuario
 */
interface IPago {
    void procesarPago(double monto);
}
class Efectivo implements IPago{
    @Override
    public void procesarPago(double monto){
        System.out.println("Pago realizado en efectivo: " +monto);
    }
}
class Tarjeta implements IPago{
    @Override
    public void procesarPago(double monto){
       System.out.println("Pago realizado con tarjeta: " +monto); 
    }
}
class Transferencia implements IPago{
    @Override
    public void procesarPago(double monto){
       System.out.println("Pago realizado con transferencia bancaria: " +monto); 
    }
}
