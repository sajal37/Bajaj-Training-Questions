import java.io.*;
import java.util.*;
import java.util.stream.*;
import java.lang.Math;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class Solution {
    static final long MOD = 1000000007L;

    public static int distanceTravel(int N, int Q, List<Integer> U, List<Integer> A, List<List<Integer>> Queries) {
        long[] pU = new long[N + 1];
        long[] pA = new long[N + 1];
        for (int i = 0; i < N; i++) {
            pU[i + 1] = pU[i] + U.get(i);
            pA[i + 1] = pA[i] + A.get(i) / 2;
        }
        long ans = 0;
        for (List<Integer> q : Queries) {
            long l = q.get(0), r = q.get(1), t1 = q.get(2), t2 = q.get(3);
            long sU = ((pU[(int)r] - pU[(int)l - 1]) % MOD + MOD) % MOD;
            long sA = ((pA[(int)r] - pA[(int)l - 1]) % MOD + MOD) % MOD;
            long dT = (t2 - t1) % MOD;
            long dT2 = ((t2 * t2 - t1 * t1) % MOD + MOD) % MOD;
            ans = (ans + sU * dT % MOD + sA * dT2 % MOD) % MOD;
        }
        return (int) ans;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        in.nextToken(); int N = (int) in.nval;
        in.nextToken(); int Q = (int) in.nval;
        List<Integer> U = new ArrayList<>(N);
        for (int j = 0; j < N; j++) { in.nextToken(); U.add((int) in.nval); }
        List<Integer> A = new ArrayList<>(N);
        for (int j = 0; j < N; j++) { in.nextToken(); A.add((int) in.nval); }
        List<List<Integer>> Queries = new ArrayList<>(Q);
        for (int i = 0; i < Q; i++) {
            Integer[] q = new Integer[4];
            for (int k = 0; k < 4; k++) { in.nextToken(); q[k] = (int) in.nval; }
            Queries.add(Arrays.asList(q));
        }
        System.out.println(distanceTravel(N, Q, U, A, Queries));
    }
}
