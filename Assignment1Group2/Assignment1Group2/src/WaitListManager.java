public class WaitListManager {
    private int waitCount;

    public WaitListManager(){
        waitCount = 0;
    }

    public int addToWaitList(){
        waitCount++;
        return waitCount;
    }
}
