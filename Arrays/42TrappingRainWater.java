// class Solution {
//     public int trap(int[] height) {
//         if(height==null || height.length==0){
//             return 0;
//         }
//         int left =0;
//         int n = height.length;
//         int right = n-1;
//         int leftmax =height[left];
//         int rightmax = height[right];
//         int trap =0;
//         while(left<right){
//             if(leftmax<rightmax){
//                 left++;
//                 leftmax = Math.max(leftmax,height[left]);
//                 trap+= Math.max(0,leftmax-height[left]);
//             }else{
//                 right--;
//                 rightmax= Math.max(rightmax,height[right]);
//                 trap+=Math.max(0,rightmax-height[right]);
//             }
            

//         }
//         return trap;
//     }
// }
class Solution {
    public int trap(int[] height) {
        int left=0;
        int n=height.length;
        int right=n-1;
        int maxleft[]=new int[n];
        int maxright[]=new int[n];
        int finalval=0;
        // int maxright=height[n-1];
        // while(left<right){
        //     if(height[left]<height[right]){
        //         left++;
        //         maxleft=Math.max(maxleft,height[left]);
        //         finalval+=maxleft-height[left];
        //     }else{
        //         right--;
        //         maxright=Math.max(maxright,height[right]);
        //         finalval+=maxright-height[right];
        //     }
        // }
        maxleft[0]=height[0];
        maxright[n-1]=height[n-1];
        for(int i=1;i<n;i++){
            maxleft[i]=Math.max(maxleft[i-1],height[i]);
        }
        for(int i=n-2;i>=0;i--){
            maxright[i]=Math.max(maxright[i+1],height[i]);
        }
        for(int i=0;i<n;i++){
            int water=Math.min(maxleft[i],maxright[i])-height[i];
            // if(water>0){
                finalval+=water;
            // }
        }
        return finalval;
    }
}