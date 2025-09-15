//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        double springCost = 1500.00;
        double summerCost = 2489.75;
        double fallCost = 1452.99;
        double winterCost = 5830.50;
        double totalMtnCost;
        System.out.println("The cost of maintenance in spring is: $" + springCost);
        System.out.println("The cost of maintenance in summer is: $" + summerCost);
        System.out.println("The cost of maintenance in fall is: $" + fallCost);
        System.out.println("The cost of maintenance in winter is: $" + winterCost);
        totalMtnCost = springCost + summerCost + fallCost + winterCost;
        System.out.println("The total maintenance cost of the year is : $" + totalMtnCost);
    }
}