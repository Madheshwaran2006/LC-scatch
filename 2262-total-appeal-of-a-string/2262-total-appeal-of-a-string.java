class Solution {
    public long appealSum(String s) {
        int[] lst = new int[26];
        long curr = 0;
        long tot = 0;
        for(int i=1; i<=s.length(); i++)
        {
            int c = s.charAt(i-1) - 'a';
            curr+=i-lst[c];
            tot+=curr;
            lst[c] = i;

        }
        return tot;
        
    }
}