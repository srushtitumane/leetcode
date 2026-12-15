class Solution {
    public int arraySign(int[] nums) {
        long product=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0)
                return signFunc(0);
            if(nums[i]<0)
                product*=-1;
        }
        return signFunc(product);
        
    }
    int signFunc(long product){
        if(product>0)
            return 1;
        else if(product<0)
            return -1;
        else
            return 0;
    }

}