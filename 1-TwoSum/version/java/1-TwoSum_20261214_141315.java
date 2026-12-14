// Last updated: 14/12/2026, 14:13:15
1import java.util.*;
2
3class Solution {
4    public int[] twoSum(int[] nums, int target) {
5        HashMap<Integer, Integer> map = new HashMap<>();
6
7        for (int i = 0; i < nums.length; i++) {
8            int need = target - nums[i];
9
10            if (map.containsKey(need))
11                return new int[]{map.get(need), i};
12
13            map.put(nums[i], i);
14        }
15
16        return new int[]{};
17    }
18}