//public class BigBasket {
//
//    public static void main(String args[]) {
//        System.out.println("Test");
//        // [2,3,4,5,-7,-3,20,1]   2,3,4,5,6,7,8,9,10    10,9,8,7,6,5,
//
//        // take array if size k;
//        // ensure that array is heapify [20, 5, 17] log k
//        //current element > smallest element in the array; then reaplace
//
////        [2,3,5,6,4]
////        10
////      3    5
////     6  4
//    }
//
//
//    public static int kLargest(int[] myArray, int k) {
//        int arrLength = myArray.length;
//
//        int[] minHeap = new int[k];
//
//        for(int i =0; i< arrLength; i++) {
//            if(minHeap[0] < myArray[i]) {
//                minHeapify(minHeap, myArray[i]);
//            }
//        }
//
//        return minHeap[0];
//    }
//
//
//    public static void minHeapify(int[] minHeap, int element) {
//    }
//}
//
//nlogk or klogn
//
//1000log7   7log1000
//
//1000log800 800log1000