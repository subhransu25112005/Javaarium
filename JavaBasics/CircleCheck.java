public class CircleCheck {
    public static void main(String[] args) {
        // Circle center and radius
        int cx = 0, cy = 0, r = 5;

        // Point coordinates
        int px = 3, py = 4;

        // Calculate distance squared
        int dx = px - cx;
        int dy = py - cy;
        int distanceSquared = dx * dx + dy * dy;
        int radiusSquared = r * r;

        // Check position
        if (distanceSquared < radiusSquared) {
            System.out.println("Point is inside the circle.");
        } else if (distanceSquared == radiusSquared) {
            System.out.println("Point is on the circle.");
        } else {
            System.out.println("Point is outside the circle.");
        }
    }
}
