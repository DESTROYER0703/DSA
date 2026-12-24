class Solution {
    public int bulbSwitch(int n) {
        long root = 0;
        while ((root + 1) * (root + 1) <= n) {
            root++;
        }
        return (int) root;
    }
}