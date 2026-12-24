class Solution {
    public int trap(int[] height) {
        int[] leftheight=new int[height.length];
        int[] rightheight=new int[height.length];

        leftheight[0]=0;
        rightheight[height.length-1]=0;

        for(int i=1;i<height.length;i++){
            leftheight[i]=Math.max(leftheight[i-1],height[i-1]);
        }

        for(int i=height.length-2;i>=0;i--){
            rightheight[i]=Math.max(rightheight[i+1],height[i+1]);
        }

        int water=0;

        for(int i=0;i<height.length;i++){
            int minhe=Math.min(leftheight[i],rightheight[i]);

            if(minhe-height[i]>=0){
                water+=minhe-height[i];
            }
        }
        
        return water;
    }
}
