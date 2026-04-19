class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> tmp = new HashMap<>();
        for(int i =0; i< nums.length; i++){
            if(tmp.containsKey(nums[i])){
                return true;
                }
            tmp.put(nums[i],1);
        }
        return false;
    }
}