class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(int i=0; i<n; i++)
        {
            freq[s.charAt(i)-'a']++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<26; i++)
        {
            if(freq[i]>0)
            {
                list.add(freq[i]);
            }
        }
        Collections.sort(list);
        int dis = list.size();
        int del = 0;
        for(int i=0; i<list.size(); i++)
        {
            if(dis<=k)
            {
                break;
            }
            del+=list.get(i);
            dis--;
        }
        return del;
        
    }
}