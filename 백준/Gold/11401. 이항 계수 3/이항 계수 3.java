import java.util.*;
import java.io.*;

public class Main {

    static final long MOD = 1000000007;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        long[] f = new long[N + 1];
        f[0] = 1;

        for (int i = 1; i <= N; i++) {
            f[i] = (i * f[i - 1]) % MOD;
        }

        long result = f[N];

        result = result * pow(f[N - K], MOD - 2) % MOD;
        result = result * pow(f[K], MOD - 2) % MOD;

        System.out.print(result);
    }

    static long pow(long base, long exp) {
        long result = 1;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = result * base % MOD;
            }

            base = base * base % MOD;
            exp /= 2;
        }

        return result;
    }
}