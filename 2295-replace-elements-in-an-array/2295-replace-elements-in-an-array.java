class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i =0 ; i<n ; i++){
            mp.put(nums[i],i);
        }
        for(int[] arr : operations){
            int val = arr[0];
            int newVal = arr[1];
            int idx = mp.get(val);
            nums[idx] = newVal;
            mp.remove(val);
            mp.put(newVal,idx);
        }
        return nums;
    }
}