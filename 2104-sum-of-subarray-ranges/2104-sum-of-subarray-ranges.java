class Solution {
    public static int mod = (int)(1e9+7);
    public long subArrayRanges(int[] a) {
        int n = a.length;
        int[] nse1= new int[n];
        int[] pse1 = new int[n];
        int[] nse2= new int[n];
        int[] pse2 = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && a[i] > a[st.peek()])
            {
                st.pop();
            }
            if(!st.isEmpty())
            pse1[i]= i-st.peek();
            else
            pse1[i] = i+1;
            st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() && a[i] >= a[st.peek()])
            {
                st.pop();
            }
            if(!st.isEmpty())
            nse1[i]= st.peek()-i;
            else
            nse1[i] = n-i;
            st.push(i);
        }

///////////////////////////////////////////////
        st.clear();
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && a[i] < a[st.peek()])
            {
                st.pop();
            }
            if(!st.isEmpty())
            pse2[i]= i-st.peek();
            else
            pse2[i] = i+1;
            st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() && a[i] <= a[st.peek()])
            {
                st.pop();
            }
            if(!st.isEmpty())
            nse2[i]= st.peek()-i;
            else
            nse2[i] = n-i;
            st.push(i);
        }
        long ans=0;
        for(int i=0;i<n;i++)
        {
            long min = (long)a[i]*nse2[i]*pse2[i];
            long max = (long)a[i]*nse1[i]*pse1[i];
            ans += (max-min);
        }
        return ans;
    }
}