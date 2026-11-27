class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) {
        int gray = i ^ (i >> 1); //using xor here
 result.add(gray);
    }
return result;
    }
}