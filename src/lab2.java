public class lab2 {
    public static void main(String[] args) {

        System.out.println("STUDENT MARKS CALCULATOR");
        int english = 78;
        int mathematics = 85;
        int science = 90;

        int total = english + mathematics + science;
        double avg = total / 3;

        System.out.println("English   :" + english);
        System.out.println("Mathematics  :" + mathematics);
        System.out.println("Science   :" + science);
        System.out.println("The total marks  :" + total);
        System.out.println("The average   :" + avg);

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("*************************************");

        System.out.println("MONTHLY SALARY CALCULATOR");

        double basicSalary = 2500.00;
        double Allowance = 300.00;
        double deduction = 150.00;

        double net = basicSalary + Allowance + deduction;

        System.out.println("basic  Salary   :" + basicSalary);
        System.out.println("Allowance   :" + Allowance);
        System.out.println("Deduction   :" + deduction);

        System.out.println("Net Salary  :" + net);

        System.out.println();
        System.out.println();
        System.out.println();

    }

}
