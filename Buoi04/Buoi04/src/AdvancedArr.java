import java.util.Arrays;

public class AdvancedArr {
    public static void main(String[] args) {
        //input:
        int[] numbers = {1,2,9};
        //muốn mảng được cập nhật và tái sử dụng mảng thì cần dùng hàm
        // hàm có tham số truyền vào là: mảng cần dùng và tham số cần thêm (pattern lặp đi lặp lại)
        numbers = addArray(numbers, 10);
        numbers = addArray(numbers, 11);
        numbers = insertArray(numbers, 0, 20);
        numbers = reverseArray(numbers);
        System.out.println(Arrays.toString(numbers));
    }

    public static int[] addArray(int[] array, int addedValue) {
        //tạo mảng mới
        int[] newArray = new int[array.length+1];
        for(int i = 0; i<array.length; i++) {
            newArray[i] = array[i];
        }
        newArray[newArray.length-1] = addedValue;
        array = newArray;

        return array;
    }

    public static int[] insertArray(int[] array, int index, int addedValue ) {
        int[] newArray = new int[array.length+1];
        //copy phần tử bên trái
        for(int i = 0; i<index; i++) {
            newArray[i] = array[i];
        }
        //chèn phần tử
        newArray[index] = addedValue;
        // copy phần tử bên phải
        for(int i = index; i<array.length; i++) {
            newArray[i+1] = array[i];
        }

        array = newArray;
        return array;
    }

    public static int[] reverseArray(int[] array) {
        // cách 1: Dùng mảng trung gian
//        int[] newArray = new int[array.length];
//        for(int i = 0; i<array.length; i++) {
//            newArray[i] = array[array.length-1-i];//-1-i để tránh trường hợp out of bounds
//        }
//
//        array = newArray;
//        return array;
        // Cách 2: Dùng 2 con trò
        int left = 0;
        int right = array.length-1;
        int temp;
        while(left <= right) {
            temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
        return array;
    }
}
