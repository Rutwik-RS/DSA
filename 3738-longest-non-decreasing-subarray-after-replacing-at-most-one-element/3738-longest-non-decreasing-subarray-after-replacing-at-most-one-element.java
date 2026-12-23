class Solution {
    public int longestSubarray(int[] a) {
        int n = a.length;
        int[] pref = new int[n];
        int[] suf = new int[n];
        Arrays.fill(pref, 1);
        Arrays.fill(suf, 1);
        for(int i=1;i<n;i++)
        {
            if(a[i]>=a[i-1])
            {
                pref[i] = pref[i-1]+1;
            }
            if(a[n-i]>=a[n-i-1])
            {
                suf[n-i-1] = suf[n-i]+1;
            }
        }
        int ans=1;
        for(int i=0;i<n;i++)
        {
            int left = (i>0)?(pref[i-1]) : 0;
            int right = (i+1<n)? (suf[i+1]) : 0;

            if( i >0 && i+1<n && a[i-1] > a[i+1])
            {
                ans = Math.max(ans,Math.max(left,right)+1);
            }
            else 
            ans = Math.max(ans,left+right+1);
        }
        return ans;
    }
}