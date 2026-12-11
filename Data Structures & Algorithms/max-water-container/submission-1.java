class Solution {
    public int maxArea(int[] heights) {
        int le=0, ri=heights.length-1;
        int res = 0;

        while(le<ri){
            int area=(ri-le)*Math.min(heights[le], heights[ri]);
            res=Math.max(res, area);

            if(heights[le]<heights[ri]){
                le++;
            }else{
                ri--;
            }
        }

        

        return res;
    }
}