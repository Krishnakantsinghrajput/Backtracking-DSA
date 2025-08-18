import java.util.Arrays;

class NextPermutation{
    public static void main(String args[]){
        int nums[]={1,2,3};
       NextPermutationmethod(nums);
    //    System.out.println(Arrays.toString(nums));
    for(int num:nums){
        System.out.print(num+" ");
    }
    }

    public static void NextPermutationmethod(int nums[]){
        int n=nums.length;
        int i=n-2;
        while(i>=0 && nums[i]>nums[i+1]){
            i--;
        }
        if(i>=0){
            int j=n-1;
            while(nums[j]<=nums[i]){
                j--;
            }
            swapMethod(nums, i, j) ;
        }
        reverseMethod(nums, i+1, n-1);
    }

    public static void swapMethod(int nums[],int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    public static void reverseMethod(int nums[],int start,int end){
while(start<end){
    swapMethod(nums, start, end);
    start++;
    end--;
}
    }
}