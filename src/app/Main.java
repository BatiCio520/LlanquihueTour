package app;

import model.Direccion;
import model.Persona;
import model.GuiaTuristico;

public class Main {

    public static void main(String[] args) {

        Direccion direccionCliente =
                new Direccion(
                        "Av. Vicente Perez Rosales",
                        123,
                        "Llanquihue",
                        "Puerto Montt",
                        "Los Lagos"
                );

        Direccion direccionGuia1 =
                new Direccion(
                        "Calle Imperial",
                        456,
                        "Puerto Varas",
                        "Puerto Montt",
                        "Los Lagos"
                );

        Direccion direccionGuia2 =
                new Direccion(
                        "Pasaje Los Volcanes",
                        789,
                        "Frutillar",
                        "Puerto Montt",
                        "Los Lagos"
                );

        Persona cliente =
                new Persona(
                        "Juan Perez",
                        "12.345.678-9",
                        "987654321",
                        "juan.perez@gmail.com",
                        direccionCliente
                );

        GuiaTuristico guia1 =
                new GuiaTuristico(
                        "Maria Soto",
                        "11.111.111-1",
                        "912345678",
                        "maria.soto@llanquihuetour.cl",
                        direccionGuia1,
                        "Tours Culturales",
                        5
                );

        GuiaTuristico guia2 =
                new GuiaTuristico(
                        "Pedro Ramirez",
                        "22.222.222-2",
                        "998877665",
                        "pedro.ramirez@llanquihuetour.cl",
                        direccionGuia2,
                        "Excursiones Lacustres",
                        8
                );

        System.out.println("=================================");
        System.out.println("CLIENTE REGISTRADO");
        System.out.println("=================================");
        System.out.println(cliente);

        System.out.println();

        System.out.println("=================================");
        System.out.println("GUIA TURISTICO 1");
        System.out.println("=================================");
        System.out.println(guia1);

        System.out.println();

        System.out.println("=================================");
        System.out.println("GUIA TURISTICO 2");
        System.out.println("=================================");
        System.out.println(guia2);
    }
}