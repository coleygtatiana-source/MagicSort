//O(n^2)

/**
 * Selection Sort
 * @author Tatiana Coley
 */
public class SelectSort{
	/**
	 * Search Through an array and swap out lowest var and highest var in each iteration pair
	 * @param arr Inputted Array
	 */
	public static void selectionSort(int[] arr){
		for(int i=0; i<arr.length-1; i++){
			int min = i;
			for(int j=i+1; j<arr.length; j++){
				if(arr[min] > arr[j]) min = j;
			}
			
			//Swap
			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
	}
}