package Practice_In_2025.Arrays;

public class ThreeConsecutiveOdds {

    public static void main(String[] args) {
        int[] array = new int[]{1, 2, 34, 3, 4, 5, 7, 23, 12};

//        int[] array = new int[]{1,1,1};
//        System.out.println(threeConsecutiveOdds(array));
        System.out.println(threeConsecutiveOdds2(array));

    }

    public static boolean threeConsecutiveOdds(int[] arr) {

        for (int i = 0; i < arr.length - 3; i++) {
            int count = 0;
            for (int j = i; j < i + 3; j++) {
                count += isOddNumber(arr[j]) ? 1 : 0;
            }
            if (count ==3){
                return true;
            }
        }
        return false;
    }

    public static boolean isOddNumber(int num) {
        return (num % 2 != 0);
    }


    public static boolean threeConsecutiveOdds2(int[] arr){
        int count = 0;

        for (int num : arr) {
            if (num % 2 != 0) {
                count++;
                if (count == 3) return true;
            } else {
                count = 0;
            }
        }

        return false;
    }
}


