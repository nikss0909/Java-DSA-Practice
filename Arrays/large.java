package JavaBasic;

public class large {
	public static void main(String[] args) {
		int arr[] = {2,4,5,3,1,};
		
		int large = arr[0];
		int secondlarge = arr[0];
		for(int i =0;i<arr.length;i++) {
			if(large<arr[i]) {
				secondlarge = large;
				large = arr[i];
			}
			else if(secondlarge<arr[i] && arr[i] != large) {
				secondlarge = arr[i];
			}
		}
		System.out.println(large);
		System.out.println(secondlarge);
	}
}
