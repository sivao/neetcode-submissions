class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // what is the target, positions, and speeds range?
        // the return type would be the number of car fleets so it is integer.
        // test cases:
        // 1) input: [10,8,4,2], speed=[5,4,2,1] target = 10, output: 1
        // 2) input: [10,8,4,2], speed=[3,4,2,1] target = 10, output: 2
        // 3) input: [10,8,4,2], speed=[3,2,2,1] target = 10, output: 4
        // 4) input: empty, speed=empty target = 10, output: 0
        // solution approaches:
        // 1)  TC:O(Nlogn), SC:O(N)
        // [4,8,9,2], [3,2,2,1] -> [3, 1, 0.3, 8] -> 8, 3, 1, 0.3
        // [4,8,9,2], [3,2,2,1] -> [9, 8, 4, 2] -> -> [0.3, 1, 3, 8]
        // [8, 3, 1, 0.3]
        if(target <= 0 || position == null || position.length == 0 || speed == null || speed.length == 0) return 0;
        int[][] twoD = new int[position.length][2];
        for(int i=0; i<position.length; ++i) {
            twoD[i][0] = target - position[i];
            twoD[i][1] = speed[i];
        }
        Arrays.sort(twoD, (a,b) -> a[0]-b[0]);
        double[] times = new double[position.length];
        for(int i=0; i<times.length; ++i) {
            times[i] = (twoD[i][0]) / (double) twoD[i][1];
        }
        Stack<Double> stack = new Stack<>();
        for(int i=0; i<times.length; ++i){
            if(stack.isEmpty() || stack.peek() < times[i]) {
                stack.push(times[i]);
            }
        }
        // 6, 9, 10, 3
        // 3, 4.5, 10, 3
        // 3, 3, 4.5, 10
        // 
        // 10, 6, 8
        // 5, 6, 2.6
        // 6, 2.6, 5
        return stack.size();
    }
}
