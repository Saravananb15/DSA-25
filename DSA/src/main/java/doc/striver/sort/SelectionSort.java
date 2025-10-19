package doc.striver.sort;

public class SelectionSort {

    public static int[] sort(int[] nums){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            int min = Integer.MAX_VALUE;
            int minVal = Integer.MAX_VALUE;
            int minIndex = 0;
            for(int j=i+1;j<n;j++){
                if(minVal>nums[j] && nums[i]>nums[j]){
                    minVal=nums[j];
                    minIndex=j;
                }
            }
            if(!(minVal == Integer.MAX_VALUE)){
                int temp = nums[i];
                nums[i]= minVal;
                nums[minIndex]=temp;
            }


        }
        return nums;
    }

    public static void main(String[] args) {
        int[] sol = sort(new int[]{ 13, 46, 24, 52, 20,9});
        for(int sols : sol){
            System.out.println(sols);
        }
    }
}