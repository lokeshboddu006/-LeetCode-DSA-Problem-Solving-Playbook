class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length(), m = words.length;
        int i = 0, j = 0;
        while(i < n && j < m){
            for(int k = 0; k < words[j].length(); k++){
                if(i >= n || s.charAt(i) != words[j].charAt(k)) return false;
                i++;
            }
            j++;
        }
        return i == n;
    }
}