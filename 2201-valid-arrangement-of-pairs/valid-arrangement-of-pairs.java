class Solution {
    public int[][] validArrangement(int[][] pairs) {
         Map<Integer, Deque<Integer>> into = new HashMap<>();  
        Map<Integer, Integer> exits = new HashMap<>();
        for (int[] p : pairs) {
            into.computeIfAbsent(p[1], k -> new ArrayDeque<>()).push(p[0]);
            exits.merge(p[0], 1, Integer::sum);
        }
        int last = pairs[0][1];  
        for (var e : into.entrySet())
            if (e.getValue().size() > exits.getOrDefault(e.getKey(), 0)) {  
                last = e.getKey();
                break;
            }
        int[][] ans = new int[pairs.length][];
        int n = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(last);
        while (!stack.isEmpty()) {
            Deque<Integer> starts = into.get(stack.peek());
            if (starts != null && !starts.isEmpty()) {
                stack.push(starts.pop());
            } else {
                int a = stack.pop();
                if (!stack.isEmpty())
                    ans[n++] = new int[] {a, stack.peek()};
            }
        }
        return ans;
    }
}