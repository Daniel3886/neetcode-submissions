class KthLargest {

    ArrayList<Integer> arr;
    int K;
    public KthLargest(int k, int[] nums) {
        arr = new ArrayList<>();
        for(int num: nums){
            arr.add(num);
        }
        K = k;
    }
    
    public int add(int val) {
        arr.add(val);
        arr.sort(Collections.reverseOrder());
        return arr.get(K-1);
    }
}
