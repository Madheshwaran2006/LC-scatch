class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> map = new HashMap<>();
        for(char[] m:mappings)
        {
            map.putIfAbsent(m[0],new HashSet<>());
            map.get(m[0]).add(m[1]);
        }
        int n = s.length();
        int m = sub.length();
        for(int i=0; i+m<=n; i++)
        {
            boolean flag = true;
            for(int j=0; j<m; j++)
            {
                char a = sub.charAt(j);
                char b = s.charAt(i+j);
                if(a!=b&&!(map.containsKey(a)&&map.get(a).contains(b))){
                    flag = false;
                    break;
                }
            }
            if(flag) return true;
        }
        return false;
    }
}