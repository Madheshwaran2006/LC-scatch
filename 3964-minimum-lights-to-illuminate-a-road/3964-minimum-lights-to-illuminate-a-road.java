class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i=0; i<n; i++)
        {
            if(lights[i]>0)
            {
                diff[Math.max(0,i-lights[i])]++;
                diff[Math.min(n-1,i+lights[i])+1]--;
            }
        }
        int lit = 0,res = 0,coveredfill = -1;
        for(int i=0; i<n; i++)
        {
            lit+=diff[i];
            if(lit == 0 && i> coveredfill)
            {
                res++;
                coveredfill = i+2;
            }
        }  
        return res;      
    }
    
}