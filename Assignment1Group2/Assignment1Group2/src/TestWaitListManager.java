public class TestWaitListManager {
    public static void main(String[] args) {
        WaitListManager waitList = new WaitListManager();

        for (int i = 0; i <=3; i++){
            int currentCount = waitList.addToWaitList();
            System.out.println("Vehicle " + i + " added to waitlist. Current count: " + currentCount);
        }
        System.out.println("Waitlist test completed.");
    }
}
