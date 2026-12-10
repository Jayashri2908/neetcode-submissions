class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;

        for(int i=0; i<n; i++){
            if(nums[i]>0){
                break;
            }
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int le=i+1,ri=n-1;

            while(le<ri){
                int sum=nums[i]+nums[le]+nums[ri];

                if(sum<0){
                    le++;
                }else if(sum>0){
                    ri--;
                }else{
                    res.add(Arrays.asList(nums[i],nums[le],nums[ri]));
                    le++;
                    ri--;

                    while(le<ri && nums[le]==nums[le-1]){
                        le++;
                    }
                    while(le<ri && nums[ri]==nums[ri+1]){
                        ri--;
                    }
                }
            }
        }
        return res;
    }
}
