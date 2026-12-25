//O(n^2)

/**
 * Classic Bubble Sort(in place)
 * @author Tatiana Coley
*/
public class BubblySort{
	

	/**
	 * Pairs of adjacent elements are compared and the elements
	 * @param Inputted Array
	 */
	public static void bubbleSort(int arr[]){
		for(int i = 0; i<arr.length-1; i++){
			for(int j=0; j<arr.length-1; j++){
				if(arr[j] > arr[j+1]){
					//Swap
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
				}
			}
		}
	}
}