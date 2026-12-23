class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        int[][] robots = new int[n][2]; //in inside array 0 index for position and 1 index for position's original index
        for(int i = 0; i < n; i++){
            robots[i][0] = positions[i];
            robots[i][1] = i;
        }
        //It sorts based on the positions index 0
        Arrays.sort(robots, (a, b) -> a[0] - b[0]);

        Stack<Integer> st = new Stack<>();

        for(int[] robot: robots){
            int index = robot[1];

            if(directions.charAt(index) == 'R'){
                st.push(index);
            } else {
                while(!st.isEmpty() && healths[index] > 0 && directions.charAt(st.peek()) == 'R'){
                    int top = st.peek();

                    if(healths[top] < healths[index]){
                        healths[top] = 0;
                        healths[index]--;
                        st.pop();
                    } else if(healths[top] == healths[index]){
                        healths[top] = 0;
                        healths[index] = 0;
                        st.pop();
                    } else {
                        healths[index] = 0;
                        healths[top]--;
                    }
                }

                if(healths[index] > 0){
                    st.push(index);
                }
            }
        }

        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(healths[i] > 0){
                ans.add(healths[i]);
            }
        }

        return ans;
    }
}