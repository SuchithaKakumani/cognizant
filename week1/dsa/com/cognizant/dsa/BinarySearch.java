package com.cognizant.dsa;

public class BinarySearch {
    
    // Returns index of target if it is present in arr[], else return -1
    int binarySearch(int arr[], int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // Check if target is present at mid
            if (arr[mid] == target)
                return mid;
                
            // If target greater, ignore left half
            if (arr[mid] < target)
                left = mid + 1;
                
            // If target is smaller, ignore right half
            else
                right = mid - 1;
        }
        
        // Target was not found
        return -1;
    }
    
    public static void main(String args[]) {
        BinarySearch ob = new BinarySearch();
        int arr[] = { 2, 3, 4, 10, 40 };
        int target = 10;
        
        System.out.println("Executing Binary Search for target: " + target);
        int result = ob.binarySearch(arr, target);
        
        if (result == -1)
            System.out.println("Element not present in array");
        else
            System.out.println("Element found at index " + result);
    }
}
