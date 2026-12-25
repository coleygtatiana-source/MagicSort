//O(N)

/**
 * Merge Sort
 * @author Tatiana Coley
*/
public class MergySort{
	
	/**
	 * Sets up the merge sort's basic functions
	 * @param arr user inputted array
	*/
	public static void mergeSort(int[] arr){
		int length = arr.length;
		
		if(length <= 1) return; //Base Case
		
		//Recursive Case
		int middle = length / 2;
		int[] left = new int[middle];
		int[] right = new int[length- middle];
		
		
		int l = 0;//Left Array Index
		int r = 0;//Right Array Index
		
		//Separate into two arrays
		for(; l<length; l++){
			if(l < middle) left[l] = arr[l];
			else {right[r] = arr[l]; r++;}
		}
		
		//Call for each side and then merge
		mergeSort(left);
		mergeSort(right);
		merge(left, right, arr);
	}
	
	/**
	 * Merge Two arrays together (in place)
	 * @param left Left array
	 * @param right Right array
	 * @param base Base array
	 */
	public static void merge(int[] left, int[] right, int[] base){
		int lengthL = base.length / 2;//Left Array Size
		int lengthR = base.length - lengthL;//Right Array Size
		int i = 0, l=0, r=0;
		
		//Merge Condition Checks
		while((i < lengthL) &&  (r < lengthR)){
			if(left[l] < right[r]){
				base[i] = left[l];
				i++; l++;
			}
			else{
				base[i] = right[r];
				i++; r++;
			}
		}
		
		//If there is only one variable left in respective array
		while(l < lengthL){
			base[i] = left[l];
			i++; l++;
		}
		while(r < lengthR){
			base[i] = right[r];
			i++; r++;
		}
		
		
	}
	
}

