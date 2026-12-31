class Solution {
    public int lastStoneWeight(int[] a) {
        while(true){
            int n=a.length;
            int first=-1,second=-1;
            for(int i=0;i<n;i++){
                if(a[i]==0) continue;
                if(first==-1 || a[i]>a[first]){
                    second=first;
                    first=i;
                }
                else if(second==-1 || a[i]>a[second]){
                    second=i;
                }
            }
            if(first==-1) return 0;
            if(second==-1) return a[first];

            a[first]-=a[second];
            a[second]=0;
        
        }
    }
}