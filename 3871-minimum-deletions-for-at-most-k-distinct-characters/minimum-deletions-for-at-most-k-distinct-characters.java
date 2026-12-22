class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) freq[ch - 'a']++;
        List<Integer> f = new ArrayList<>();
        for (int x : freq){
            if (x > 0){ 
                f.add(x);
            }
        }
        Collections.sort(f);
        int remove = Math.max(0, f.size() - k);
        int ans = 0;
        for (int i = 0; i < remove; i++) ans += f.get(i);

        return ans;
    }
}