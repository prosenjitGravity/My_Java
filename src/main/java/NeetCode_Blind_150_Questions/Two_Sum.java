package NeetCode_Blind_150_Questions;

public class Two_Sum {

    public static void main(String[] args) {
        int[] arr =twoSum(new int[]{2, 11, 7, 15}, 9);
    }

    public static int[] twoSum(int[] nums, int target) {
        int index = 0;
        int length = nums.length;
        while (index < length - 1) {
            int j = index + 1;
            while (j < length) {
                if ((nums[index] + nums[j]) == target) {
                    return new int[] {index,j};
                }
                j++;
            }
            index++;
        }
        return null;
    }
}
