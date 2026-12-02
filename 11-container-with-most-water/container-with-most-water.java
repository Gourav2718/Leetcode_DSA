class Solution {
    public int maxArea(int[] height) {
        int sp = 0;
        int ep = height.length - 1;
        int maxcap = 0;


        while(sp < ep){
            int h = Math.min(height[sp], height[ep]);
            int width = ep - sp;
            int currcap = h * width;
            maxcap = Math.max(currcap, maxcap);



            if(height[sp] < height[ep]){
                sp++;
            }else{
                ep --;
            }
        }

        return maxcap;
    }
}