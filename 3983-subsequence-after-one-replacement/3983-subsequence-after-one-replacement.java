class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0;
        int b = 0;
        int n = s.length();
        int m = t.length();
        for(int i=0; i<m; i++)
        {
            char ch = t.charAt(i);
            if(a<n&&s.charAt(a) == ch)
            {
                a++;
            }
            a = Math.max(a,b+1);
            if(b<n&&s.charAt(b) == ch)
            {
                b++;
            }
            if(a == n) return true;

        }
        return false;
        
    }
}