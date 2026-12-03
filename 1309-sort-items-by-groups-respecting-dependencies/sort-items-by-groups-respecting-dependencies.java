class Solution {
    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree) {
        int count = graph.size();
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int neighbor : graph.get(curr)) {
                if (--inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return order.size() == count ? order : Collections.emptyList();
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph = new ArrayList<>(groupCount);
        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[groupCount];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int g = 0; g < groupCount; g++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemInDegree[i]++;

                int fromGroup = group[prev];
                if (fromGroup != toGroup) {
                    groupGraph.get(fromGroup).add(toGroup);
                    groupInDegree[toGroup]++;
                }
            }
        }
        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree);
        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree);
        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }
        List<List<Integer>> groupedItems = new ArrayList<>(groupCount);
        for (int g = 0; g < groupCount; g++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }
        int[] ans = new int[n];
        int pos = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[pos++] = item;
            }
        }
        return ans;
    }
}