public class AccountOnlineStatus {
    private boolean isOnline = true;
    private AccountObserver[] observers = new AccountObserver[10];
    private int observerCount;

    public void addObserver(AccountObserver observer) {
        if (observerCount < observers.length) {
            observers[observerCount] = observer;
            observerCount++;
        }
    }

    public void setOnline(boolean status) {
        if (isOnline != status) {
            isOnline = status;
            for (int i = 0; i < observerCount; i++) {
                observers[i].update(isOnline);
            }
        }
    }
    public boolean getOnline() {
        return isOnline;
    }
}
