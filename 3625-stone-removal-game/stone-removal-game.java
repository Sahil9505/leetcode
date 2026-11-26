class Solution {
    public boolean canAliceWin(int n) {
        int a = 10;
        int turn = 1;
        while (n >= a) {
            n = n - a;
            a--;
            turn++;
        }
        return turn % 2 == 0;
    }
}
