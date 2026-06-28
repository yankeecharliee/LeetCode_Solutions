class Solution {
    public long maxSum(int[] nums, int k, int mul) {
        int[] arr = new int[k];
        
        Arrays.sort(nums);
        int x=0;
        for(int i=nums.length-1;x<k;i--){
            arr[x]=nums[i];
            x++;
        }
        
        long sum = 0;
        
        if (mul >= k) {
            for (int i = 0; i < k; i++) {
                sum += (long)arr[i] * mul;
                mul--;
            }
        } else if (k > mul) {   // use else-if
            int j = 0;
            while (mul > 0 && j < k) {
                sum += (long)arr[j] * mul;
                mul--;
                j++;
            }
            for (int h = j; h < k; h++) {
                sum += arr[h];
            }
        } 
        
        return sum;
    }
}

