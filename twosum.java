class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i =0;
        int j=1;
        int n = nums.length;
        while ( i < n){
            j = i+1;
            while (j < n){
                if(nums[i]+nums[j] == target){
                    return new int[] {i,j};
                }
                j++;
            }
            i++;
        }
        return new int[]{0,0};
            
        }
        
    }
