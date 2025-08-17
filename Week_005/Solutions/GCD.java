package Week_005.Solutions;

public class GCD {
    public static void main(String[] args) {
        System.out.println(gcd1(20, 28));
        System.out.println(gcd1(60, 36));

        System.out.println(gcd2(20, 28));
        System.out.println(gcd2(60, 36));

        System.out.println(gcd3(20, 28));
        System.out.println(gcd3(60, 36));
    }
    static int gcd1(int a, int b){
        int gcd = 0;
        for(int i = 1; i < Math.min(a, b); i++){
            if(a%i==0 && b%i == 0) gcd = i;
        }
        return gcd;
    }
    static int gcd2(int a, int b){
        // euclidean algo
        while(a>0 && b>0){
            if(a>b) a %= b;
            else b %= a;
        }
        return (a == 0) ? b : a;
    }
    static int gcd3(int a, int b){
        if(b==0) return a;
        return gcd3(b, a%b);
    }
}
