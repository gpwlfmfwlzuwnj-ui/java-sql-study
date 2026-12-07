// 계좌 입출금 및 잔액 검증 AI에게 받아 스스로 적어 연습해보기
public class AccountPractice {

    private String ownerName;
    private int balance;

    public AccountPractice(String ownerName, int balance) {
        this.ownerName = ownerName;
        if (balance < 0) {
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("입금액은 0보다 커야 합니다.");
            return;
        }
        this.balance += amount;
        System.out.println(amount + "원 입금 완료. 현재 잔액: " + this.balance + "원");
    }

    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("출금액은 0보다 커야 합니다.");
            return;
        }
        if (this.balance < amount) {
            System.out.println("잔액이 부족합니다. 현재 잔액: " + this.balance + "원");
            return;
        }
        this.balance -= amount;
        System.out.println(amount + "원 출금 완료. 현재 잔액: " + this.balance + "원");
    }

    public void printInfo() {
        System.out.println("예금주: " + this.ownerName + " / 잔액: " + this.balance + "원");
    }

    public static void main(String[] args) {
        AccountPractice acc1 = new AccountPractice("우진", 10000);
        acc1.printInfo();

        acc1.deposit(5000);
        acc1.withdraw(3000);
        acc1.withdraw(20000); // 잔액이 부족한지 테스트 하기!!
        acc1.printInfo();
    }
}
