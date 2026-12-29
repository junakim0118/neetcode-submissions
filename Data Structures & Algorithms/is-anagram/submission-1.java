class Solution {
    public boolean isAnagram(String s, String t) {
        //make the strings into a char array
        //sort the array
        //compare them

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        if(sArray.length!=tArray.length){
            return false;
        }
        Arrays.sort(sArray);
        Arrays.sort(tArray);
        for (int i=0;i<sArray.length;i++){
            if (sArray[i]!=tArray[i]){
                return false;
            }
        }
        return true;
    }
}
