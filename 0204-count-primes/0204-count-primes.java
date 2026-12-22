import java.util.*;

class Solution {
    public int countPrimes(int n) {
        int primeCount = 0;

        if (n < 2) {
            return 0;
        }

        boolean prime[] = new boolean[n+1];
        Arrays.fill(prime,true);

        prime[0] = false;
        prime[1] = false;

        for(int p=2; p <= n/p; p++) {
            if(!prime[p]) {
                continue;
            }

            for(int factor=p; factor <= n/p; factor++) {
            int multiple = factor*p;
            prime[multiple] = false;
        }
        }

        

        for(int i=2; i<n; i++) {
            if(prime[i]) {
                primeCount++;
            }
        }

        return primeCount;
    }
}