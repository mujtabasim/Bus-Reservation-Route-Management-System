package algorithms;

import models.Bus;

public class MergeSort {

    // Main sorting method
    public static void sort(Bus[] buses) {

        if (buses == null || buses.length <= 1) {
            return;
        }

        mergeSort(buses, 0, buses.length - 1);
    }

    // Divide the array into smaller halves
    private static void mergeSort(Bus[] buses, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSort(buses, left, mid);

            mergeSort(buses, mid + 1, right);

            merge(buses, left, mid, right);
        }
    }

    // Merge two sorted halves
    private static void merge(Bus[] buses, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Bus[] leftArray = new Bus[n1];
        Bus[] rightArray = new Bus[n2];

        // Copy data into temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArray[i] = buses[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = buses[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Compare and merge elements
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

        // Copy remaining elements from left array
        while (i < n1) {

            buses[k] = leftArray[i];

            i++;
            k++;
        }

        // Copy remaining elements from right array
        while (j < n2) {

            buses[k] = rightArray[j];

            j++;
            k++;
        }
    }
}
