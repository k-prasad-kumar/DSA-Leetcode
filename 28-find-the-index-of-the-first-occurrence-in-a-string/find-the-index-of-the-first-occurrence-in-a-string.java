class Solution {
    // my own way
    // public boolean isStrOccur(String haystack, String needle, int i){
    //     if(haystack.length()-i < needle.length()) return false;

    //     int j=0;
    //     while(i < haystack.length() && j < needle.length()){
    //         if(haystack.charAt(i++) != needle.charAt(j++)) return false;
    //     }   

    //     return true;
    // }
    public int strStr(String haystack, String needle) {
        // own way
        // if(haystack.length() < needle.length()) return -1;

        // for(int i=0; i<haystack.length(); i++) {
        //     if(haystack.charAt(i) == needle.charAt(0)) {
        //         if(isStrOccur(haystack, needle, i)) return i;
        //     }
        // }

        // return -1;

        // optimised way
        if(haystack.indexOf(needle) >= 0) return haystack.indexOf(needle);
        else return -1;

        // terenary operator
        // return haystack.indexOf(needle) >= 0 ? haystack.indexOf(needle) : -1;
    }
}