import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String PartyAffiliation = "";

        System.out.print("Enter your party affiliation: ");
        PartyAffiliation = in.nextLine();

        if (PartyAffiliation.equalsIgnoreCase("D"))
        {
            System.out.println("You get a Democratic Donkey!");
        } else if (PartyAffiliation.equalsIgnoreCase("R"))

        {
            System.out.println("You get a Republican Elephant!");
        } else if (PartyAffiliation.equalsIgnoreCase("I"))

        {
            System.out.println("You get an Independent person!");
        }
        else
            {
            System.out.println("You something other than these 3 affiliations!");
            }
    }
}