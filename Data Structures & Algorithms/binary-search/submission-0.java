class Solution {
    public int search(int[] nums, int target) {
        int l=0, r = nums.length - 1;
        while(l<=r){
            int ind = (l+r) / 2;
            if(nums[ind] == target)
                return ind;
            else if (target < nums[ind])
                r = ind-1;
            else
                l = ind+1;
        }

        return -1;
    }
}
