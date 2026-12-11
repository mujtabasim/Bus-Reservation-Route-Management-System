
package algorithms;

import models.Bus;

public class QuickSort {

    public static void sort(Bus[] buses) {
        if (buses == null || buses.length <= 1) {
            return;
        }

        quickSort(buses, 0, buses.length - 1);
    }

    private static void quickSort(Bus[] buses, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(buses, low, high);

            quickSort(buses, low, pivotIndex - 1);
            quickSort(buses, pivotIndex + 1, high);
        }
    }

    private static int partition(Bus[] buses, int low, int high) {

        int pivot = buses[high].getBusId();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (buses[j].getBusId() <= pivot) {

                i++;

                Bus temp = buses[i];
                buses[i] = buses[j];
                buses[j] = temp;
            }
        }

        Bus temp = buses[i + 1];
        buses[i + 1] = buses[high];
        buses[high] = temp;

        return i + 1;
    }
}
