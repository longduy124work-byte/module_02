import java.util.Arrays;

public class GatherArray {
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,7,9};
        int[] arr2 = {2,4,6,8,10};
        int[] arr3 = gatherArray(arr1, arr2);
        System.out.println(Arrays.toString(arr3));
    }

    public static int[] gatherArray(int[] array1, int[] array2) {
        int[] finalArray = new int[array1.length + array2.length];
//        for(int i = 0; i<array1.length; i++) {
//            finalArray[i] = array1[i];
//        }
//        for(int j = 0; j <array2.length; j++) {
//            finalArray[array1.length+j] = array2[j];
//        }
        // Cách 2: arraycopy
        System.arraycopy(array1, 0, finalArray, 0, array1.length);
        System.arraycopy(array2, 0, finalArray, array1.length, array2.length);

        return finalArray;
    }
}
