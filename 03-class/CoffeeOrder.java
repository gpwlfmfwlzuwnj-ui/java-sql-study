package Ch06_Class.문제;

public class CoffeeOrder {
    public static void main(String[] args) {
        Coffee[] orders = new Coffee[3];
        orders[0] = new Coffee();
        orders[1] = new Coffee("카페라떼", 5000);
        orders[2] = new Coffee("바닐라라떼", 5500);

        orders[1].sizeUp();
        orders[2].sizeUp(500);

        int totalPrice = 0;
        int maxPrice = orders[0].getPrice(); 
        
        for (int i = 0; i < orders.length; i++) {
            orders[i].showInfo();

            totalPrice += orders[i].getPrice();

            if (orders[i].getPrice() > maxPrice) {
                maxPrice = orders[i].getPrice();
            }
        }

        System.out.println("총 결제 금액 : " + totalPrice + "원");
        System.out.println("가장 비싼 음료 가격 : " + maxPrice + "원");
        Coffee.showTotalOrder();
    }
}
