// Program to calculate the product and sum of digits and print their difference.

public class ProductAndSumOfDigits{
    public static void main(String[] args) {
        int n=12345;
        int product=1;
        int sum=0;
        while(n>0){
            int lastDigit=n%10;
            product=product*lastDigit;
            sum=sum+lastDigit;
            n=n/10;
        }
        System.out.println(product-sum);
    }
}