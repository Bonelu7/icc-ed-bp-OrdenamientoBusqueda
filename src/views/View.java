package views;

import java.util.Scanner;
import models.Person;

public class View {
    private Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n==== MENU ====");
        System.out.println("1. Ingresar personas");
        System.out.println("2. Agregar persona");
        System.out.println("3. Ordenar personas");
        System.out.println("4. Buscar persona");
        System.out.println("5. Mostrar personas");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public Person inputPerson() {
        System.out.print("Nombre: ");
        String name = sc.next();
        System.out.print("Edad: ");
        int age = sc.nextInt();
        return new Person(name, age);
    }

    public int selectSortingMethod() {
        System.out.println("\n== Métodos de Ordenamiento ==");
        System.out.println("1. Burbuja por Nombre (ASC)");
        System.out.println("2. Selección por Nombre (DESC)");
        System.out.println("3. Inserción por Edad");
        System.out.println("4. Inserción por Nombre");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public int selectSearchCriterion() {
        System.out.println("\n Menu ");
        System.out.println("1. Busca por Edad");
        System.out.println("2. Busca por Nombre");
        System.out.print("Opción:");
        return sc.nextInt();
    }

    public void displayPersons(Person[] persons) {
        System.out.println("\n Lista de Personas ");
        for (Person p : persons) System.out.println(p);
    }

    public void displaySearchResult(Person p) {
        if (p == null) System.out.println("No se encontro la persona.");
        else System.out.println("Encontrado:" + p);
    }

    public int inputAge() {
        System.out.print("Edad que busca:");
        return sc.nextInt();
    }

    public String inputName() {
        System.out.print("Nombre que se busca:");
        return sc.next();
    }
}

