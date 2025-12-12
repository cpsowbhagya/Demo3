package Array_Pgms;

import java.util.Arrays;

public class ThirdMax {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 4, 25, 37, 35 };
		Arrays.sort(arr); // Sort in ascending order

		int count = 1;
		int thirdMax = arr[arr.length - 1]; // Start with max element

		for (int i = arr.length - 2; i >= 0; i--) {
			if (arr[i] != thirdMax) {
				thirdMax = arr[i];
				count++;
			}
			if (count == 3) {
				break;
			}
		}

		System.out.println("3rd Maximum Number: " + thirdMax);
	}
}
