class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        HashSet<Integer> set3 = new HashSet<>();

        for (int n : nums1) {
            set1.add(n);
        }

        for (int n : nums2) {
            set2.add(n);
        }

        for (int n : nums3) {
            set3.add(n);
        }

        for (int n : set1) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for (int n : set2) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for (int n : set3) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) >= 2) {
                list.add(key);
            }
        }

        return list;
    }
}