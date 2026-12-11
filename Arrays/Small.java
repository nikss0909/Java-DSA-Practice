package JavaBasic;

public class Small {
	public static void main(String[] args) {
		int arr[] = {12,13,59,583,1,76};
		
		int small = arr[0];
		int secondsmall = arr[0];
		
		for(int i =0;i<arr.length;i++) {
			if(small>arr[i]) {
				secondsmall = small;
				small = arr[i];
			}
			else if(secondsmall > arr[i] && arr[i] != small) {
				secondsmall = arr[i];
			}
		}
		System.out.println(small);
		System.out.println(secondsmall);	
	}
}
