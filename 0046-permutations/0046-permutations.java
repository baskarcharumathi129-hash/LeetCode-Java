class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> l1=new ArrayList<>();
        
        bt(nums,0,l1);
        return l1;
    }
    public  void bt(int[] a,int k ,List<List<Integer>> l){
        if(k==a.length){
        List<Integer> l2=new ArrayList<>();
        for(int h:a)
        l2.add(h);
        l.add(l2);
        }
        for(int i=k;i<a.length;i++){
            swap(a,k,i);
            bt(a,k+1,l);
            swap(a,k,i);
        }
    }
    public void swap(int[] a,int k,int i){
        int t=a[i];
        a[i]=a[k];
        a[k]=t;
    }
}