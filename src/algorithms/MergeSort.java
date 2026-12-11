
package algorithms;

import models.Bus;
import models.Route;

public class MergeSort {

    // Sort buses by Bus ID
    public static void sort(Bus[] buses) {

        if (buses == null || buses.length <= 1) {
            return;
        }

        mergeSort(buses, 0, buses.length - 1);
    }

    private static void mergeSort(Bus[] buses, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSort(buses, left, mid);
            mergeSort(buses, mid + 1, right);

            merge(buses, left, mid, right);
        }
    }

    private static void merge(Bus[] buses, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Bus[] leftArray = new Bus[n1];
        Bus[] rightArray = new Bus[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = buses[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = buses[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (leftArray[i].getBusId() <= rightArray[j].getBusId()) {
                buses[k] = leftArray[i];
                i++;
            } else {
                buses[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            buses[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            buses[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // Sort routes by Route ID
    public static void sortRoutes(Route[] routes) {

        if (routes == null || routes.length <= 1) {
            return;
        }

        mergeSortRoutes(routes, 0, routes.length - 1);
    }

    private static void mergeSortRoutes(Route[] routes, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSortRoutes(routes, left, mid);
            mergeSortRoutes(routes, mid + 1, right);

            mergeRoutes(routes, left, mid, right);
        }
    }

    private static void mergeRoutes(Route[] routes, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Route[] leftArray = new Route[n1];
        Route[] rightArray = new Route[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = routes[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = routes[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (leftArray[i].getRouteId() <= rightArray[j].getRouteId()) {
                routes[k] = leftArray[i];
                i++;
            } else {
                routes[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            routes[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            routes[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
