package p4275_traffic_signal_color

class Solution {
    fun trafficSignal(timer: Int): String {
        return when {
            timer == 0 -> "Green"
            timer == 30 -> "Orange"
            timer > 30 && timer <= 90 -> "Red"
            else -> "Invalid"
        }
    }
}
