class Solution {
    public int minimumPushes(String word) {
        int n = word.length();
        int totalPushes = 0;
        
        // First 8 letters cost 1 push each
        // Next 8 letters cost 2 pushes each
        // Next 8 letters cost 3 pushes each
        // And so on...
        for (int i = 0; i < n; i++) {
            totalPushes += (i / 8) + 1;
        }
        
        return totalPushes;
    }
}
