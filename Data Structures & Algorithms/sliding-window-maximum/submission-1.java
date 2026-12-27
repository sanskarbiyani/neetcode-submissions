class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayList<Integer> retVal = new ArrayList<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int n = nums.length;

        for(int i=0; i<k; ++i){
            maxHeap.offer(nums[i]);
        }

        retVal.add(maxHeap.peek());
        for(int i=k; i<n; ++i){
            maxHeap.remove(nums[i-k]);
            maxHeap.offer(nums[i]);
            retVal.add(maxHeap.peek());
        }

        return retVal.stream().mapToInt(Integer::intValue).toArray();
    }
}
