import java.util.*;
public class ChooseKElementsWithMaximumSum {
    public static long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        long[] ans = new long[n];

        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> Integer.compare(nums1[a], nums1[b]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long sum = 0;

        int i = 0;

        while (i < n) {
            int j = i;

            while (j < n && nums1[indices[j]] == nums1[indices[i]]) {
                ans[indices[j]] = sum;
                j++;
            }

            for (int x = i; x < j; x++) {
                int idx = indices[x];

                pq.offer(nums2[idx]);
                sum += nums2[idx];

                if (pq.size() > k) {
                    sum -= pq.poll();
                }
            }

            i = j;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums1 = {4, 2, 1, 5, 3};
        int[] nums2 = {10, 20, 30, 40, 50};
        int k = 2;
        long[] result = findMaxSum(nums1, nums2, k);
        System.out.println(Arrays.toString(result));
    }
}