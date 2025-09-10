import java.util.Arrays;
import java.util.List;

public class ArraysDemo {
    public static void main(String args[]) {
        System.out.println("Start Preparation");
        // Declare two dimensional char array
        char[][] arr = {
                {'H', 'E', 'L', 'L', 'O'},
                {'W', 'O', 'R', 'L', 'D'}
        };
        //declare char array without initialization
        char[][] arr2 = new char[2][5];
        arr2[0][0] = 'H';

        char[] singleDimArr = {'H', 'E', 'L', 'L', 'O'};

        String str = "HELLO";
        char[] charArray = str.toCharArray(); // Important
        String str2 = charArray.toString();
        String s3 = new String(charArray); // Important
        String s4 = new String(arr[1]);
        System.out.println(str2);
        System.out.println(s3);
        System.out.println(s4);

        Integer num = 123;
        String numStr = num.toString();
        System.out.println(numStr);

        int[] numbers = {1, 2, 3, 4, 5};
        String[] strArr = new String[2]; // Important
        ArraysDemo[] demoArr = new ArraysDemo[2]; // Important
        ArraysDemo[] demoArr2 = {new ArraysDemo(), new ArraysDemo()};

        System.out.println("End Preparation");

        //Array to List
        List<Integer> list = Arrays.asList(1,2,3,4,5);

//        List<Integer> list2 = Arrays.asList(numbers); // int array to List is not possible: Important
        Integer[] numbers2 = {1, 2, 3, 4, 5};
        List<Integer> list2 = Arrays.asList(numbers2); // Integer array to List is possible: Important
        //list2 to array
        Integer[] arrFromList = list2.toArray(new Integer[0]); // Important
        System.out.println(list);
        System.out.println(list2);
        System.out.println(Arrays.toString(arrFromList));



    }
}
