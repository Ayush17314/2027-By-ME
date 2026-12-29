import java.util.*;
public class LC121 {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxprofit=0;

        for(int i=0;i<prices.length;i++){

            minPrice =Math.min(prices[i],minPrice);

            int profit= prices[i]-minPrice;

            maxprofit= Math.max(profit, maxprofit);
        }

        return maxprofit;
    }

    public static void main( String args[]){
        int prices[]={7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    } 
}
 

