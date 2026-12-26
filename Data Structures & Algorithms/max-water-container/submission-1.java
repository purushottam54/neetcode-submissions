class Solution {
    public int maxArea(int[] heights) {

        int l=0;
        int r=heights.length-1;
        int maxh=0;

        while(l<r){
            int w=r-l;
            int h=Math.min(heights[r],heights[l]);
            int area=w*h;
             maxh=Math.max(maxh,area);

            if(heights[l]<heights[r]){
                l++;
            }else{
                r--;
            }
        
        }

        return maxh;
        
    }
}
