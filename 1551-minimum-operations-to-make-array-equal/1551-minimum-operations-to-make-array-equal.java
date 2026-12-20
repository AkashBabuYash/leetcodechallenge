class Solution {
    public int minOperations(int n) {
        int ans=0;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=2*i+1;
        }

        int start=0;
        int end=arr.length;
        while(start<end){
            int s=start;
            int t=end-1;
            while(arr[s]!=arr[t]){
                arr[t]-=1;
                arr[s]+=1;
                ans++;
            }
            start++;
            end--;
        }
        return ans;
        
    }
}