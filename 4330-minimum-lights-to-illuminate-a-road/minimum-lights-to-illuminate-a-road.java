class Solution {
    public int minLights(int[] lights) {
        int[] tes=new int[lights.length+1];
        int res=0;
        for(int i=0;i<lights.length;i++){
            int v=lights[i];
            if(v>0){
                int left=Math.max(0,i-v);
                int right=Math.min(lights.length-1,i+v);
                tes[left]++;
                tes[right+1]--;
            }
        }
        boolean[] light=new boolean[lights.length];
        int t=0;
        for(int i=0;i<lights.length;i++){
            t=t+tes[i];
            if(t>0)
                light[i]=true;
        }
        int ext=-1;
        for(int i=0;i<lights.length;i++){
            if(light[i]||i<=ext)
                continue;
            res++;
            int m=Math.min(i+1,lights.length-1);
            ext=Math.min(light.length-1,m+1);
        }
        return res;
    }
}