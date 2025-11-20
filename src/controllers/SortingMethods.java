package controllers;

import models.Person;

public class SortingMethods {

    public void sortByNameWithBubble(Person[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].getName().compareTo(arr[j + 1].getName()) > 0) {
                    Person tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
    }

    public void sortByNameWithSelectionDes(Person[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].getName().compareTo(arr[max].getName()) > 0) {
                    max = j;
                }
            }
            Person temp = arr[i];
            arr[i] = arr[max];
            arr[max] = temp;
        }
    }

    public void sortByAgeWithInsertion(Person[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Person key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getAge() > key.getAge()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public void sortByNameWithInsertion(Person[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Person key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getName().compareTo(key.getName()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}

