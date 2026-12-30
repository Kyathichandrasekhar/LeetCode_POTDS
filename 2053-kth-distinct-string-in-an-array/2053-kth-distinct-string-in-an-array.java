class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        int n = arr.length;

        for(int i = 0; i < n; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int count = 0;
        String ans = "";

        for(int i = 0; i < n; i++){
            if(map.get(arr[i]) == 1){
                count++;

                if(count == k){
                    ans = arr[i];
                    return ans;
                }
            }
        }

        return ans;
    }
}