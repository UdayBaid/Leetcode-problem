class Solution {
    public int removeDuplicates(int[] nums) {
        TreeSet<Integer>set=new TreeSet<>();
        for(int i:nums)set.add(i);
        int i=0;
        for(int j:set){
            nums[i++]=j;
        }
        return i;
    }
}