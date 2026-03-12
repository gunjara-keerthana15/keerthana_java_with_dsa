package sortingandsearching;

public class binarysearch {

	
		public binarysearch(int arr[],int x) {
			int low=0,high=arr.length-1;
			while(low<=high) {
				int mid=low+(high-low)/2;
				if(arr[mid]==x)
					return;
				if(arr[mid]<x)
					low=mid+1;
				else
					high=mid-1;
			}
			return;
		}
		public static void main(String args[]) {
			int arr[]= {2,3,4,10,40};
			int x=10;
			int result=binarysearch(arr,x);
			if(result==-1)
				System.out.println("element is not present in array");
			else
				System.out.println("element is present at"+"index"+result);

			// TODO Auto-generated method stub

		}
		private static int binarysearch(int[] arr, int x) {
			// TODO Auto-generated method stub
			return 0;
		}// TODO Auto-generated method stub

	}


