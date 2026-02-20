public class ReverseInteger{
    static int ReverseInteger(int n){
        int ans = 0;
        while(n!=0){
            int digit=n%10;
            ans = ans*10+digit;
            n=n/10;
        }
        return ans;
    }
    public static void main(String[] args){
        int number = 1234;
        int result = ReverseInteger(number);
        System.out.println(result);
    }
}
