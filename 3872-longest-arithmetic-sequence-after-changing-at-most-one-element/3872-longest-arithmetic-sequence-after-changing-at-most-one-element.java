class Solution {
    public int longestArithmetic(int[] a) {
        int n = a.length;
        int[] pref = new int[n];
        int[] suf = new int[n];
        if(n<=2) return n;
        Arrays.fill(pref, 2);
        Arrays.fill(suf, 2);
        pref[0] =1;
        suf[n-1] =1;
        int ans = 2;
        for(int i=2;i<n;i++)
        {
           if(a[i] - a[i-1] == a[i-1] - a[i-2])
           {
            pref[i] = pref[i-1]+1;
           }
        }
        for(int i=n-3;i>=0;i--)
        {
           if(a[i] - a[i+1] == a[i+1] - a[i+2])
           {
            suf[i] = suf[i+1]+1;
           }
        }
        for(int i=0;i<n;i++)
        {
            if(i>0) ans = Math.max(ans,pref[i-1] +1);
            if(i+1<n) ans = Math.max(ans,suf[i+1] +1);
            if(i>0 && i+1<n)
            {
                int gap = a[i+1] - a[i-1];
                if(gap%2==0)
                {
                    int d = gap/2;
                    int leftLen = (i>=2 && a[i-1] - a[i-2] == d)?pref[i-1] : 1;
                    int rightLen = (i + 2 < n && a[i + 2] - a[i + 1] == d) ? suf[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
            
        }
        return ans;
    }
}