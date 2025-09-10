import java.util.*;

public class LR {


    public static class Image {
        int id;
        String image;

        Image(int id, String image) {
            this.id = id;
            this.image = image;
        }
    }


    public static class LRUCache {

        Map<Integer, String> hashMap;
        Deque<Integer> myQueue;
        public static int cacheSize = 5;

        LRUCache () {
            hashMap = new HashMap<>();
            myQueue = new LinkedList<>();
        }

        public void addElement() {

        }

        public void deleteElement() {

        }

        public void getElement(Image image) {

            String imageValue = hashMap.get(image.id);

            if(imageValue == null) {
                if(hashMap.size() == cacheSize) {
                    int i = myQueue.removeFirst();
                    hashMap.remove(i);
                }
                myQueue.addLast(image.id);
                hashMap.put(image.id, image.image);
            } else {
                myQueue.remove(image.id);
                myQueue.addLast(image.id);
            }
        }
    }


    public static void main(String args[]) {
//        Image iamge1 = new Image(1, "image1");
//        Image iamge2 = new Image(2, "image2");
//        Image iamge3 = new Image(3, "image3");
//        Image iamge4 = new Image(4, "image4");
//        Image iamge5 = new Image(5, "image5");

        LRUCache lruCache = new LRUCache();
//        lruCache.getElement(iamge1);
//        lruCache.getElement(iamge2);
//        lruCache.getElement(iamge3);
//        lruCache.getElement(iamge4);
//        lruCache.getElement(iamge5);
//        lruCache.getElement(iamge3);

        for(int i =0; i<100; i++) {
            Image iamge1 = new Image(i, "image" + i);
            lruCache.getElement(iamge1);
        }

        System.out.println(lruCache.myQueue);


    }


}

//HashMap <identifier, Image>

