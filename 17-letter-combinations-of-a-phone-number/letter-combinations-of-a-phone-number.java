class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.isEmpty()) return res;
        res.add("");
        String[] keys = {"", "", "abc", "def", "ghi","jkl", "mno", "pqrs", "tuv", "wxyz"};
        for (char dig: digits.toCharArray()) {
            String letters = keys[dig- '0'];
            List<String> temp = new ArrayList<>();
            for (String pre : res) {
                for (char ch : letters.toCharArray()) {
                    temp.add(pre + ch);
                }
            }
            res = temp;
        }
        return res;
    }
}