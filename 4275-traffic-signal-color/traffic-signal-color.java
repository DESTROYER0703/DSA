class Solution {
     private static final int GREEN_TIMER = 0;
    private static final int ORANGE_TIMER = 30;
    private static final int RED_MAX_TIMER = 90;
    public String trafficSignal(int timer) {
        if (timer == GREEN_TIMER) {
            return "Green";
        }
        if (timer == ORANGE_TIMER) {
            return "Orange";
        }
        if (timer > ORANGE_TIMER && timer <= RED_MAX_TIMER) {
            return "Red";
        }
        return "Invalid";
       

    }
}