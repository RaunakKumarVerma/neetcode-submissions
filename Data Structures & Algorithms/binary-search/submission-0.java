class Solution {
    public int search(int[] nums, int target) {
        
        
            return bsearch(nums, 0,nums.length -1, target );
        
        
    }

    public int bsearch( int[] nums,int i, int j, int target){
        int m = (j+i)/2;

        if (i <= j){
            if(nums[j] ==target) { 
                return j;
            }
       
        else if (nums[m] > target){
            return bsearch(nums, 0,m-1, target ); 
        }
        else  {
            return bsearch(nums, m+1, j, target );
        }
        
        }
        return -1;
    }
}
