package LeetCodeJava;


import java.util.*;

public class PancakeSorting {

    public static List<Integer> pancakeSort(int[] arr) {
        List<Integer> result = new ArrayList<>();

        for (int size = arr.length; size > 1; size--) {

            int maxIndex = 0;

            for (int i = 1; i < size; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }

            if (maxIndex == size - 1) {
                continue;
            }

            if (maxIndex != 0) {
                reverse(arr, maxIndex);
                result.add(maxIndex + 1);
            }

            reverse(arr, size - 1);
            result.add(size);
        }

        return result;
    }

    private static void reverse(int[] arr, int end) {
        int left = 0;
        int right = end;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 4, 1};

        System.out.println(pancakeSort(arr));
        System.out.println(Arrays.toString(arr));
    }
}
