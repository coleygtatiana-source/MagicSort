//O(N log(N))

/**
 * Quick Sort (in place)
 * @author Tatiana Coley
*/

public class QuikSort{
	
	
	/**
	 * Sorts array recursively based on an established pivot point. Left of the pivot point is lower and the Right of the pivot point is higher than the pivot.
	 * @param arr Inputted Array
	 * @param start Array Starting Point
	 * @param end Array End Point (length-1)
	 */
	public static void quickSort(int[] arr, int start, int end){
		if(end <= start) return;//Base Case
		
		//Recursive Case
		int pivot = part(arr, start, end);
		quickSort(arr, start, pivot-1);//Left of Pivot Point
		quickSort(arr, pivot+1, end);//Right of Pivot Point
		
	}	
	
	/**
	 * Sorts based on the Pivot Point
	 * @param arr Inputted Array
	 * @param start Array Starting Point
	 * @param end Array End Point
	 * @return pivot point
	 */
	 
	public static int part(int[] arr, int start, int end){
		int pivot = arr[end];
		int i = start-1;
		
		//Sort
		for(int j = start; j<=end-1; j++){
			if(arr[j]<pivot){//Move to the Left Side
				i++;
				//Swap
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		
		i++; int temp = arr[i];
		arr[i] = arr[end];
		arr[end] = temp;
		
		return i;
	}
	
}