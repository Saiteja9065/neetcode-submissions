class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> numset = new HashSet<>();
        for(int x:nums){
            if(!numset.add(x)){
                return true;
            }
        }
        return false;
    }
}