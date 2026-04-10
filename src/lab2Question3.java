public class lab2Question3 {
    public static void main(String[] args) {
        System.out.println("**********************************");

        System.out.println("SHOPPING BILL CALCULATOR");

        int item1 = 10;
        int item2 = 34;
        int item3 = 45;

        int total = item1 + item2 + item3;
        double discount = total * 0.10;
        double finalPayment = total - discount;

        System.out.println("Total price  :" + total);
        System.out.println("Discount   :" + discount);
        System.out.println("Final Payement   :" + finalPayment);
        System.out.println();
        System.out.println("**********************************");

        System.out.println();
        System.out.println("TEMPERATURE CONVERTER");

        int celsius = 25;
        double fah = (celsius * 9 / 5) + 32;
        System.out.println("The Temprature in Celsius  :" + celsius);
        System.out.println("The Temprature in Fahrenheit    :" + fah);

        System.out.println();
        System.out.println("************************************************");
        System.out.println("RECTANGLE AREA AND PERIMETER");

        int length = 8;
        int width = 5;
        int area = length * width;
        int per = 2 * (length + width);

        System.out.println("Length  :" + length + "     and the width   :" + width);
        System.out.println("The area   :" + area);
        System.out.println("The Perimeter  :" + per);

    }

}
