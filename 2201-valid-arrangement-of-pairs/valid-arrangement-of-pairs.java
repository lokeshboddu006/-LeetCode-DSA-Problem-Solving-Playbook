import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] edge : pairs) {
            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] result = new int[pairs.length][2];
        int write_idx = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        int prev_node = -1;
        boolean has_prev = false;

        while (!st.isEmpty()) {
            int curr = st.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pop();
                st.push(next);
            } else {
                st.pop();
                if (has_prev) {
                    result[write_idx--] = new int[]{curr, prev_node};
                }
                prev_node = curr;
                has_prev = true;
            }
        }

        return result;
    }
}