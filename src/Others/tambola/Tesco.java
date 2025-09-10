package Others.tambola;

/*
Others.tambola.Tesco gets millions of orders every day with an average basket size of 100 items. Others.tambola.Tesco Business has got some regulations around selling products online and in stores. These regulations are mandatory from legal and business perspective to enforce for all order transactions.
You are given an order with a list of products in the shopping cart/basket with productid, product Category and quantity. And also, Restriction Rules on Qty and Qty/Category.
Example:
Ordered items in the shopping cart/basket
Item-1 -> productid=1, category=Paracetamol, quantity=3
Item-2 -> productid=2, category=analgesic, quantity=3
Item-3 -> productid=3, category=chocolate, quantity=8
Item-4 -> productid=4, category= Paracetamol, quantity=2
Business Restriction rules:
Cannot buy more than 10 Quantity of any products - BulkBuyLimit
Cannot buy more than 5 Quantity of paracetamol products – BulkBuyLimitCategory

Write a restriction rule engine to run the restriction check against the shopping cart/basket and return the status as to MET/BREACHED indicating restriction status for the given restriction rules.
For the above given example, the restriction status returned would be MET.

*/

import java.util.HashMap;

public class Tesco {


    public static void main(String[] args) throws InterruptedException {
        System.out.println("Others.tambola.Tesco Order Restriction Check started");
        RuleEngine ruleEngine = new RuleEngine();
        ruleEngine.setBulkBuyLimit(10);
        ruleEngine.addRule("Paracetamol", 5);
        ruleEngine.addRule("chocolate", 5);

        System.out.println(ruleEngine.validate("Paracetamol", 6));
        System.out.println(ruleEngine.validate("chocolate", 12));
        System.out.println(ruleEngine.validate("Paracetamol", 16));
        System.out.println(ruleEngine.validate("chocolate", 4));

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {

            }
        });
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {

            }
        });

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        /*TestCases
         1. Rule( BulkBuyLimit = 20 ; Paracetamol = 6; chocolate = 3)
         2. Rule( BulkBuyLimit = 20 ; Paracetamol = 6; chocolate = 0)
         3. Rule( BulkBuyLimit = 20 ; Paracetamol = 0; chocolate = 6)
         4. Rule( BulkBuyLimit = 20 ; Paracetamol = 30; chocolate = 3)
         5. Rule( BulkBuyLimit = 0 ; Paracetamol = 6; chocolate = 3)
         6. Rule( BulkBuyLimit = 10);
         7. Rule( Paracetamol = 6; chocolate = 3)
         */

    }
}


 class RuleEngine {
    private HashMap<String, Integer> rulebook = new HashMap<>();
    private Integer bulkBuyLImit = 10;
    public void addRule(String category, Integer quantity) {
        rulebook.put(category, quantity);
    }

    public String validate(String category, Integer quantity) {
        if(quantity > bulkBuyLImit) {
            return "BREACHED";
        }

        if(rulebook.containsKey(category) && quantity > rulebook.get(category)) {
            return "BREACHED";
        }
        return "MET";
    }
     public void setBulkBuyLimit(Integer bulkBuyLimit) {
        this.bulkBuyLImit = bulkBuyLimit;
     }
     public Integer getBulkBuyLimit() {
        return bulkBuyLImit;
     }

}




