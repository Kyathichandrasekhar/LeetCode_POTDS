class Solution {
    public int[] findArray(int[] pref) {
        int arr[] = new int[pref.length];

        arr[0] = pref[0];
        int l =0;
        int r =1;
        while(r<pref.length){
            arr[l+1] = pref[r] ^ pref[l];
            l++;
            r++;
        }
        return arr;
    }
}