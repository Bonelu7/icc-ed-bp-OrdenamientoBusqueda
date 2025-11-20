package controllers;

import models.Person;
import views.View;
import java.util.ArrayList;

public class Controller {
    private View view;
    private SortingMethods sorter;
    private SearchMethods searcher;
    private ArrayList<Person> persons = new ArrayList<>();

    public Controller(View view, SortingMethods sorter, SearchMethods searcher) {
        this.view = view;
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public void start() {
        int option;
        do {
            option = view.showMenu();
            switch (option) {
                case 1:
                    inputPersons();
                    break;
                case 2:
                    addPersons();
                    break;
                case 3:
                    sortPersons();
                    break;
                case 4:
                    searchPerson();
                    break;
                case 5:
                    view.displayPersons(persons.toArray(new Person[0]));
                    break;
                case 0:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (option != 0);
    }

    public void inputPersons() {
        System.out.print("¿Cuántas personas desea ingresar?: ");
        int n = new java.util.Scanner(System.in).nextInt();
        persons.clear();
        for (int i = 0; i < n; i++) {
            persons.add(view.inputPerson());
        }
    }

    public void addPersons() {
        persons.add(view.inputPerson());
    }

    public void sortPersons() {
        if (persons.isEmpty()) {
            System.out.println("No hay personas para ordenar.");
            return;
        }

        Person[] arr = persons.toArray(new Person[0]);
        int op = view.selectSortingMethod();

        switch (op) {
            case 1:
                sorter.sortByNameWithBubble(arr);
                break;
            case 2:
                sorter.sortByNameWithSelectionDes(arr);
                break;
            case 3:
                sorter.sortByAgeWithInsertion(arr);
                break;
            case 4:
                sorter.sortByNameWithInsertion(arr);
                break;
            default:
                System.out.println("Método de ordenamiento incorrecto.");
                return;
        }

        persons.clear();
        for (Person p : arr) persons.add(p);

        System.out.println("Personas ordenadas correctamente.");
    }

    public void searchPerson() {
        if (persons.isEmpty()) {
            System.out.println("Lista vacía.");
            return;
        }

        Person[] arr = persons.toArray(new Person[0]);
        int op = view.selectSearchCriterion();
        Person result = null;

        switch (op) {
            case 1:
                if (!searcher.isSortedByAge(arr)) {
                    System.out.println("Debe ordenar por edad antes de buscar.");
                    return;
                }
                int age = view.inputAge();
                result = searcher.binarySearchByAge(arr, age);
                break;

            case 2:
                if (!searcher.isSortedByName(arr)) {
                    System.out.println("Debe ordenar por nombre antes de buscar.");
                    return;
                }
                String name = view.inputName();
                result = searcher.binarySearchByName(arr, name);
                break;

            default:
                System.out.println("Opcion no valida.");
                return;
        }

        view.displaySearchResult(result);
    }
}

