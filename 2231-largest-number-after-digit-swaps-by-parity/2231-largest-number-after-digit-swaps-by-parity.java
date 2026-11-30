
class Solution {
    public int largestInteger(int num) {
        char[] arr = String.valueOf(num).toCharArray();

        for (int i = 0; i < arr.length; i++) {
            int max = i;

            for (int j = i + 1; j < arr.length; j++) {
                int a = arr[j] - '0';
                int b = arr[max] - '0';

                if (a % 2 == b % 2 && a > b) {
                    max = j;
                }
            }

            if (max != i) {
                char temp = arr[i];
                arr[i] = arr[max];
                arr[max] = temp;
            }
        }

        return Integer.parseInt(new String(arr));
    }
}
