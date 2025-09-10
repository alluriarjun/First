public class StringAdd {

    public static String add(String n1, String n2) {
        StringBuffer result = new StringBuffer("");

        char[] char1 = n1.toCharArray();
        char[] char2 = n2.toCharArray();

        int char1length = char1.length;
        int char2length = char2.length;

        int carrier = 0;
        int number1 = 0;
        int number2 = 0;

        int addition = 0;

        while(char1length > 0 || char2length > 0) {

            number1 = char1length > 1 ? Integer.parseInt(String.valueOf(char1[char1length-1])) : 0;
            number1 = char1length > 1 ? Integer.parseInt(String.valueOf(char2[char2length-1])) : 0;

            addition = number1 + number2 + carrier;

            result.append(addition%10);
            carrier = addition/10;



            char1length -= 1;
            char2length -= 1;


        }


        return result.reverse().toString();
    }


    public static void main(String args[]) {
        System.out.println("result is :" + add("123456", "12345"));

        System.out.println("TEst");
    }
}
