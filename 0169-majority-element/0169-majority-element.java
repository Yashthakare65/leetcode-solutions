import java.util.Arrays;
class Solution {
    public static int majorityElement(int nums[]) {
    // int count=0;
    // int candidate=-1; //ans
    
    //     for(int i=0;i<nums.length;i++){
    //      if(count==0){
    //         candidate =nums[i];
    //         count=1;
    //      }else{
    //         if(nums[i]==candidate){
    //             count++;
    //         }else{
    //             count--;
    //         }
    //      }
    //     }

    //     count=0;
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]==candidate){
    //             count++;
    //         }
    //         if(count>(nums.length/2)){
    //             return candidate;
    //         }
    //     }
    //     return -1;

    // for(int i=0;i<nums.length;i++){
    //     int frequency=0;
    //     for(int j=0;j<nums.length;j++){
    //         if(nums[i]==nums[j]){
    //             frequency++;
    //         }
    //     }
    //     if(frequency>(nums.length/2)){
    //         return nums[i];
    //     }
    // }
    // return -1;

    // Arrays.sort(nums);
    // int frequency=1;
    // int ans=nums[0];
    //  if(nums.length==1){
    //         return nums[0];
    //     }
    // for(int i=0;i<nums.length-1;i++){
       
    //     if(nums[i]==nums[i+1]){
    //         frequency++;
    //     }else{
    //         frequency=1;
    //         ans=nums[i+1];
    //     }
    //     if(frequency>(nums.length/2)){
    //         return ans;
    //     }
    // }
    // return -1;

    int freq=0;
    int ans=-1;
    for(int i=0;i<nums.length;i++){
        if(freq==0){
            ans=nums[i];
        }
        if(ans==nums[i]){
            freq++;
        }else{
            freq--;
        }
    }
    
    freq=0;
    for(int i=0;i<nums.length;i++){
        if(ans==nums[i]){
            freq++;
        }
        if(freq>(nums.length/2)){
            return ans;
        }
    }
    return -1;
    }
    

    public static void main(String args[]){
        int nums[]={3,2,3};
        System.out.println("Output:- "+majorityElement(nums));
    }
}