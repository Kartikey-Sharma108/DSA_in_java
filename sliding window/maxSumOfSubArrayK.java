class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        int low = 0;
        int high = k - 1;
        int sum = 0;

        for (int j = low; j <= high; j++) {
            sum += arr[j];
        }

        int result = sum;

        while (high < arr.length - 1) {
            sum -= arr[low];
            low++;
            high++;
            sum += arr[high];

            result = Math.max(sum, result);
        }

        return result;
    }
}