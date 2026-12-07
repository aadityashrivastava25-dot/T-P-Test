public class Problem2 {
    public static void main(String[] args) {
        int blockedZones[] = {2, 5};
        System.out.println(validRoutes(6, blockedZones));
    }
    public static int validRoutes(int n, int noFlyZones[]) {
        // Tabulation
        boolean isBlocked[] = new boolean[n + 1];

        for(int notFly : noFlyZones) {
            if(notFly >= 0 && notFly <= n) {
                isBlocked[notFly] = true;
            }
        }

        int dp[] = new int[n+1];
        dp[0] = 1;

        for(int i = 1; i < n + 1; i++) {
            if(isBlocked[i]) {
                dp[i] = 0;
            }
            else {
                int oneStep = dp[i - 1];
                int twoSteps = (i >= 2) ? dp[i - 2] : 0;
                int threeSteps = (i >= 3) ? dp[i - 3] : 0;

                dp[i] = oneStep + twoSteps + threeSteps;
            }
        }
        return dp[n];
    }
}
