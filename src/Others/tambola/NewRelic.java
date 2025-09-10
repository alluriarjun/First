package Others.tambola;

/*
1 2 3
4 5 6
7 8 9
  0
Above is the standard dial-pad that you see in telephones. Consider the Knight from the game of Chess, it moves 2 places in one direction and then one place perpendicular to that direction. So if the Knight is on digit 0 on the dial-pad above, it can jump to either 4 or 6. If it’s on 2, it can jump to 7 or 9. From 4, it can jump to 0, 3 or 9 and so on.

Now implement a function called generateUniqueNumbers with the signature below that takes the starting point of the Knight on the dial-pad and the number of hops that it HAS to make and returns a list of phone numbers that the Knight can dial given these constraints. Hops is always greater than 0 and start ranges from 0 to 9.

string[] generateUniqueNumbers(int start, int hops)

start -> 0-9
hops -> >0
Examples

generateUniqueNumbers(0, 1) => [ '04', '06' ]
generateUniqueNumbers(0, 2) => [ '040', '049', '043', '060', '067', '061' ]
generateUniqueNumbers(5, *) => [] */

import java.io.*;
import java.util.*;

/*
 * To execute Java, please define "static void main" on a class
 * named Solution.
 *
 * If you need more classes, simply define them inline.
 */

class NewRelic {
    public static int totalLength = 0;
    public static List<String> totalHops;
    public static Map<Character, List<Character>> staticMap = new HashMap<>();

    public static List<List<Character>> main(Character start, int hops) {

        List<List<Character>> resultList = new ArrayList<>();

//        resultList.add();
        // 0 -> '04', '06'
        //1 -> '16', '18'
//        getTheList(resultList, hops);
        return resultList;

    }

    public static void getTheList(List<String> resultList, int hops) {


//        for(Character i : staticMap.get(start)) {
//
//        }


    }
}
