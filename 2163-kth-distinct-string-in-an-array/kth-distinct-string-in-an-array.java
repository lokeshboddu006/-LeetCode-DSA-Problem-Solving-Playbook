class Solution {
    public String kthDistinct(String[] arr, int k) {
                Map<String, Long> count = Arrays.stream(arr)
            .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        return Arrays.stream(arr)
            .filter(s -> count.get(s) == 1)
            .skip(k - 1)
            .findFirst()
            .orElse("");
    }
}