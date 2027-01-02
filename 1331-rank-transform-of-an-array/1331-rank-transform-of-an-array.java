class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] res=new int[arr.length];
        int[] nums=arr.clone();
        Arrays.sort(nums);
        HashMap<Integer,Integer> map=new HashMap<>();
        int rank=1;
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],rank);
                rank++;
            }
        }
        for(int i=0;i<arr.length;i++)
            res[i]=map.get(arr[i]);
        return res;
        
    }
}