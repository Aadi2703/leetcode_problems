class Solution {
    public int removeDuplicates(int[] nums) {
 HashMap<Integer,Integer> map  = new HashMap<>();
 int j = 0 ;
 for(int i = 0 ; i < nums.length;i++){
int count = map.getOrDefault(nums[i],0);
if(count<2){
    nums[j] = nums[i];
    j++;
    map.put(nums[i],count+1);
}

 }
 return j;
    }
}