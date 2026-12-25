/**
 * @author Tatiana Coley
 * @verison 1.0
*/

import java.util.Scanner;
import java.util.Random;

public class MagicSort{
	
	public static void PrintArray(int[] arr){
		for(int elem : arr) System.out.print(elem + " ");
	}
	
	public static int displayMenu(){
		System.out.println("Choose Your Sorting Function: " + "\n" +
		"1: Merge Sort"+ "\n" +
		"2: Quick Sort"+ "\n" +
		"3: Selection Sort"+ "\n" +
		"4: Bubble Sort"+ "\n" +
		"5: Insertion Sort"+ "\n" +
		"Selection: "
		);
		
		Scanner myObj = new Scanner(System.in);
		String str = myObj.nextLine();
		return Integer.parseInt(str);
	}
	
	public static int[] displayArray(){
		System.out.println("Your Array: ");
		
		int[] arr = new int[10];
		
		for(int i=0; i<10; i++){
			arr[i] = (int) (Math.random() * 301);//[0, 301)
		}
		
		PrintArray(arr);
		
		return arr;
	}
	
	public static void main(String[] args){
		
		int[] arry = displayArray();
		System.out.println("");
		int choice = displayMenu();
		
		switch(choice){
			case 1: MergySort.mergeSort(arry);
			case 2: QuikSort.quickSort(arry, 0 , arry.length-1);
			case 3: BubblySort.bubbleSort(arry);
			case 4: SelectSort.selectionSort(arry);
			case 5: InsertSort.insertionSort(arry);
			
		}
		
		PrintArray(arry);
	}	
}
