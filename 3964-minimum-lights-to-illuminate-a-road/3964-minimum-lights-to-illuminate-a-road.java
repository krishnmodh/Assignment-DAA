class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i =0;i<n;i++){
            if(lights[i] > 0){
                int v= lights[i];
            int left = Math.max(0,i-v);
            int right = Math.min(n-1,i+v);
            diff[left]++;
            diff[right+1]--;
        }
    }
            int sum =0;
            int ans = 0;
            int darkcount = 0;
            for(int i =0;i<n;i++){
                sum += diff[i];
                if(sum==0){
                    darkcount++;

                }else{
                    ans += (darkcount+2)/3;
                    darkcount =0;
                }
            }
                    ans += (darkcount+2)/3;
                    return ans;
    }
}