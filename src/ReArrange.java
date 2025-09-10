import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ReArrange {

    public static int[] rearrange(int[] myArray) {

        int length = myArray.length;
        Set<Integer> hashSet = new HashSet<>();
        int j = length - 1;
        int i = 0;
        while(i < j) {
            if(hashSet.contains(myArray[i])) {
                int temp = myArray[j];
                myArray[j] = myArray[i];
                myArray[i] = temp;
                j--;
            } else {
                hashSet.add(myArray[i]);
                i++;
            }

        }

        return myArray;
    }
    public static void main(String args[]) {
       int[] myArray = {1,1,1};
       System.out.println(rearrange(myArray));


    }
}
