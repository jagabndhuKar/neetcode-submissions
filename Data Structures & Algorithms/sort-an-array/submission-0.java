class Solution {
    public int[] sortArray(int[] nums) {
     quickSort(nums, 0 , nums.length -1);
     return nums;
    }

    public static void quickSort(int[] nums, int left, int right) {
    if (left >= right) {
        return;
    }

    // Random pivot avoids O(n²) on already-sorted input
    int r = left + (int) (Math.random() * (right - left + 1));
    int tmp = nums[r];
    nums[r] = nums[right];
    nums[right] = tmp;

    int pivot = nums[right];
    int i = left; // everything before i is < pivot

    for (int j = left; j < right; j++) {
        if (nums[j] < pivot) {
            tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
            i++;
        }
    }

    // put pivot in its final position
    tmp = nums[i];
    nums[i] = nums[right];
    nums[right] = tmp;

    quickSort(nums, left, i - 1);
    quickSort(nums, i + 1, right);
}
}