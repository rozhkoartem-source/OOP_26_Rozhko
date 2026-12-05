public class accountInfo implements AccountObserver {
    String accountName;
    int accountId;
    int accountBalance;
    String accountLocation;
    String accountStatus;

    int dayTime;
    int monthTime;
    int yearTime;

    void showStatus() {
        System.out.println("Аккаунт: " + accountName);
        System.out.println("Айді: " + accountId);
        System.out.println("Гаманець: " + accountBalance);
        System.out.println("Регіон: " + accountLocation);
        System.out.println("Створено: " + dayTime + "."+ monthTime + "." + yearTime);
    }

    void showAccountStatus() {
        System.out.println("Статус: " + accountStatus);
    }

    public accountInfo(String accountName) {
        this.accountName = accountName;
    }

    @Override
    public void update(boolean isOnline) {
        if (isOnline) {
            System.out.println(accountName + ": У мережі");
        } else {
            System.out.println(accountName + ": У офлайні");
        }
    }
}