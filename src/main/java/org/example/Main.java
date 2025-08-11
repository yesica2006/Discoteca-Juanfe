package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado=new Scanner(System.in);
        String rojo="\u001b[31m";
        System.out.println(rojo+ "*** Discoteca Perro Negro");
        String purpura="\u001b[35m";
        System.out.println(purpura+ "Bienvenido: 🐺");
        System.out.println("*********************");

        System.out.println("Gracias por visitarnos, comenzaremos la reserva:");
        System.out.println("Digita tu documento de identidad");
        String documento=leerTeclado.nextLine();

        System.out.println("digita el año de nacimiento: ");
        Integer año= leerTeclado.nextInt();
        System.out.println("digita el mes de nacimiento: ");
        Integer Mes= leerTeclado.nextInt();
        System.out.println("digitael dia de nacimiento: ");
        Integer dia= leerTeclado.nextInt();

        }


        //Programando fechas:
        LocalDate fechaNacimiento=LocalDate.of(2006,2,11);
        LocalDate fechaHoy=LocalDate.now();
        Long dias=ChronoUnit.DAYS.between(fechaNacimiento,fechaHoy);
        Long meses=ChronoUnit.MONTHS.between(fechaNacimiento,fechaHoy);
        Long años=ChronoUnit.YEARS.between(fechaNacimiento,fechaHoy);

        System.out.println("Nacio en:"+fechaNacimiento);
        System.out.println("hoy es:"+fechaHoy);
        System.out.println("En meses usted tiene:"+meses);
        System.out.println("En dias usted tiene:"+dias);
        System.out.println("En años usted tiene:"+años);

        }
}