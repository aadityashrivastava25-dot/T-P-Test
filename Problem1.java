public class Problem1 {
    public static void main(String[] args) {
        int blockedFloors[] = {2, 4};
        System.out.println(nWays(6, blockedFloors));
    }
    public static int nWays(int n, int blocked[]) {
        // Tabulation
        boolean isBlocked[] = new boolean[n + 1];

        for(int floor : blocked) {
            if(floor >= 0 && floor <= n) {
                isBlocked[floor] = true;
            }
        }
        if(isBlocked[0]) return 0;

        int dp[] = new int[n+1];
        dp[0] = 1;

        for(int i = 1; i < n + 1; i++) {
            if(isBlocked[i]) {
                dp[i] = 0;
            }
            else {
                int oneStep = dp[i - 1];
                int twoSteps = (i >= 2) ? dp[i - 2] : 0;

                dp[i] = oneStep + twoSteps;
            }
        }
        return dp[n];
    }
}


