public class accountInfo {
    String accountName;
    int accountId;
    int accountBalance;
    String accountLocation;
    String accountStatus;

    int dayTime;
    int monthTime;
    int yearTime;

    private static accountInfo instance;
    private accountInfo(String accountName, int accountId, int accountBalance,
                        String accountLocation, int dayTime, int monthTime,
                        int yearTime, String accountStatus) {

        this.accountName = accountName;
        this.accountId = accountId;
        this.accountBalance = accountBalance;
        this.accountLocation = accountLocation;
        this.accountStatus = accountStatus;

        this.dayTime = dayTime;
        this.monthTime = monthTime;
        this.yearTime = yearTime;
    }

    public static accountInfo getInstance(String accountName, int accountId, int accountBalance,
                                          String accountLocation, int dayTime, int monthTime,
                                          int yearTime, String accountStatus) {
        if (instance == null) {
            instance = new accountInfo(accountName, accountId, accountBalance,
                    accountLocation, dayTime, monthTime, yearTime, accountStatus);
        }
        return instance;
    }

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
}