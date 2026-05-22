class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer>freqMap = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            freqMap.put(nums[i],freqMap.getOrDefault(nums[i],0)+1);
        }
        
        List<Map.Entry<Integer,Integer>> freqList = new ArrayList<>(freqMap.entrySet());
        freqList.sort((a,b) -> b.getValue() - a.getValue());
        int[] result = new int[k];
        for(int j=0;j<k;j++){
            result[j] = freqList.get(j).getKey();
        }
        return result;
    }
}
