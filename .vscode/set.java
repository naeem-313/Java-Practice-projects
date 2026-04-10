public class set {
    public static void main(String[] args) {

        car ca = new car("Lambo", "red", 2025);
        ca.getcolor("blue");
        ca.getmodel("2026");

        System.out.print(ca.name + "    " + ca.color);

    }

}
