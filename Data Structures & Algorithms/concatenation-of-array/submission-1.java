class Solution {
    public int[] getConcatenation(int[] nums) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        for(int i=0; i<nums.length; i++){
            numbers.add(nums[i]);
        }
        for(int i=0; i<nums.length; i++){
            numbers.add(nums[i]);
        }
        int[] result = new int[numbers.size()];
        for(int i=0; i<numbers.size(); i++){
            result[i] = numbers.get(i);
        }
        return result;
    }
}