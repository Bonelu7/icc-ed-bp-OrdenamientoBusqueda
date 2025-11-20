package controllers;

import models.Person;

public class SearchMethods {

    public boolean isSortedByAge(Person[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            if (arr[i].getAge() > arr[i + 1].getAge()) return false;
        return true;
    }

    public boolean isSortedByName(Person[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            if (arr[i].getName().compareTo(arr[i + 1].getName()) > 0) return false;
        return true;
    }

    public Person binarySearchByAge(Person[] arr, int age) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid].getAge() == age) return arr[mid];
            if (arr[mid].getAge() < age) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }

    public Person binarySearchByName(Person[] arr, String name) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].getName().compareTo(name);
            if (cmp == 0) return arr[mid];
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
}
