package Others.tambola;

public class Tekion {
    public static void main(String args[]) {
        System.out.println("Others.tambola.Tekion");
    }

    public static void getfromLRU(String key) {

    }

}
/*
getfromLRU(Key)

LinkedList node = hashMap.get(key);

LinkedList first = linkedlist.first;
node.previous.next = node.next
node.next.previous = node.previous

first.previous = node
node.next = first;
node.previous= null

return node.value;



putFromLRU(node) {
Add it to first
LinkedList first = linkedlist.first;

node.next = first
first.previous = node

if(list.size() > limit)
{
LinkedList last = linkedlist.last;
last.remoove
last.previous = null

}

}


 */


/*
List of specialisations need to done in sequence

public  int[] getrightSequence(int[][] sequence) {
Hash<Integer, List<Integer>> hashMap = new HashMap<>();
Set<Integer> hashSet = new HashSet<>();
for(int[] order: sequence) {
   List<Integer> list = hashmap.getORDefault(order[0])
   list.add(order[1))
   hashmap.put(order[0], list )

   set.add(list[0]);
   set.add(list[1])
}

While((int i = set.get() ) != null) {
  int[] dependencies = hashmap.get(i)
   if dependencies.length = 0 {
      result.add(i)
   } else {
       for(int dependency : dependencies) {
         int dep= getdepedency(dependency)
         result.add(i)
       }
   }

}

public int getdepedency(i) {
dependencies = hashmap.getORDefault(i)
  if( dependencies = nil) {
  set.remove(i)
  return i;
  }
  else {
   getdepedency(dependencies.first)
  }
}




 */

