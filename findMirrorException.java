class Solution {
    public int findMirrorException(int[] nums) {
       HashSet<Integer> set= new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        for(int x:nums){
            int rev=0;
            int temp=x;
            while(temp>0){
                rev=10*rev+temp%10;
                temp/=10;
            }
            if(!set.contains(rev)){
                return x;
            }
        }
        return -1;
    }
        

}©leetcode
