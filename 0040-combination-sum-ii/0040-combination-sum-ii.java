class Solution {

    public static void findCom(int index, int[] arr, int target,
                               Set<List<Integer>> ans, List<Integer> ds) {

        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        if (index == arr.length) {
            return;
        }

        if (arr[index] <= target) {

            ds.add(arr[index]);

            findCom(index + 1, arr, target - arr[index], ans, ds);

            ds.remove(ds.size() - 1);
        }

        // Skip duplicate elements
        int next = index + 1;

        while (next < arr.length && arr[next] == arr[index]) {
            next++;
        }

        findCom(next, arr, target, ans, ds);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        Set<List<Integer>> ans = new HashSet<>();

        findCom(0, candidates, target, ans, new ArrayList<>());

        return new ArrayList<>(ans);
    }
}