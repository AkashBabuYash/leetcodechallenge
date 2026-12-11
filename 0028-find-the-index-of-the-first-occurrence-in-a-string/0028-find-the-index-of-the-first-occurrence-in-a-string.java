class Solution {
    public int strStr(String haystack, String needle) {
        int ans=-1;
        if(needle.length()>haystack.length()){
            return ans;
        }
        int n=needle.length();
        for(int i=0;i<=haystack.length()-n;i++){
            String sub=haystack.substring(i,n+i);
            if(sub.equals(needle)){
                ans=i;
                break;
            }

        }
        return ans;
        
    }
}