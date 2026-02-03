public class Practice {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,4,3,4};
        System.out.println(findDiff(arr));
    }

    public static int findDiff(int[] numbers) {
        // ví dụ về mảng int[] arr = {1,2,1,3,4,3,4} => trả ra 2
        for (int i = 0; i < numbers.length; i++) {
            //đếm số lần xuất hiện của từng phần tử
            int count = 0;
            for (int j = i+1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    count++;
                }
            }
            if (count == 0) {
                return numbers[i];
            }
        }

        return -1;
    }
}
