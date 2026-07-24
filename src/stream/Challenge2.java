package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
Challenge 2: The E-Commerce Cart (Medium)
Scenario: You are calculating the final checkout price for a user's cart, but you need to ignore cheap items and apply a discount.
Data: List<Double> cartPrices = Arrays.asList(150.0, 4000.0, 50.0, 2500.0, 8000.0);
Task: 1. Filter out any item that costs strictly less than 1000.
2. Apply a 10% discount to the remaining items (multiply by 0.9).
3. Use .reduce() to calculate the total sum of the discounted items.
4. Since reduce returns an Optional<Double>, safely print the total or print 0.0 if the cart was empty.
Expected Output: 13050.0
 */
public class Challenge2 {
    public static void main(String[] args) {
        List<Double> cartPrices = Arrays.asList(150.0, 4000.0, 50.0, 2500.0, 8000.0);

        Optional<Double> total = cartPrices.stream()
                .filter((amt)->amt>=1000)
                .map((amt)->amt*0.9)
                .reduce( Double::sum);
        double ans = total.orElse(0.0);

        //I am unable to use optional and reduce together, ide gave me that function. If I am using orElse, direclty with optional it is giving me error

        System.out.println(ans);
    }

}
