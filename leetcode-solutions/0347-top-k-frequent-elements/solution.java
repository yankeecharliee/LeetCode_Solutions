class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int []arr=new int[k];
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }else{
                map.put(nums[i],1);
            }

        }
        int max=0;
        int can=0;
        for(int i=0;i<k;i++){
            max=0;
            for(int key: map.keySet()){
                int val=map.get(key);
                if(val>max){
                    max=val;
                    can=key;
                }
                }arr[i]=can;
                map.put(can,0);
            }
        
        return arr;
    }
}
