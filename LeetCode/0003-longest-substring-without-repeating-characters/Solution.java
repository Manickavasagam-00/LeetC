class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] l=new int[256];
        for(int i=0;i<256;i++){
            l[i]=-1;
        }
        int le=0;
        int ma=0;
        for(int r=0;r<s.length();r++){
            int ch=s.charAt(r);
            if(l[ch]>=le){
                le=l[ch]+1;
            }
            l[ch]=r;
            int length=r-le+1;
            if(length>ma){
                ma=length;
            }
        }
        return ma;
    }
}