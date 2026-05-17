import java.io.File;
import java.util.*;


/**
 * EconomicDatabase shows countries based on Economic Freedom Index from the Heritage Foundation
 * @author 26mensahb
 * @version 05.17.2026
 */
public class EconomicDatabase {
    private ArrayList<Country> database;
    private String[] categories;
    private int sortBy;
    private CountryComparator myComparator;

    public EconomicDatabase() {
        database = new ArrayList<>();
    }

    /**
     * reads the csv and populates with countries
     */
    public void populateDatabase() {
        Scanner sc = null;
        try {
            sc = new Scanner(new File("data/IEF_2026_data.csv"));
            //populate the categories for each country for menu use
            if (sc.hasNextLine()) {
                categories = sc.nextLine().split(",");
                System.out.println("DEBUG: " + Arrays.toString(categories));
            }
            String[] temp;
            while (sc.hasNextLine()) {
                temp = sc.nextLine().split(",");
                database.add(new Country(temp[0], Double.parseDouble(temp[2]), Double.parseDouble(temp[3]), Double.parseDouble(temp[4]), Double.parseDouble(temp[5]), Double.parseDouble(temp[6]), Double.parseDouble(temp[7]), Double.parseDouble(temp[8]), Double.parseDouble(temp[9]), Double.parseDouble(temp[10]), Double.parseDouble(temp[11]), Double.parseDouble(temp[12]), Double.parseDouble(temp[13]), Double.parseDouble(temp[14])));
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * prints the database sorted by the user entered input
     */
    public void printDatabase() {
        for (Country c : database) {
            System.out.println(c.toDisplayString(sortBy, getCategoryName(sortBy)));
        }
    }

    private String getCategoryName(int cat) {
        switch (cat) {
            case 0:
                return "Country Name";
            case 1:
                return "Overall Score";
            case 2:
                return "Property Rights";
            case 3:
                return "Gov. Integrity";
            case 4:
                return "Judicial Effect.";
            case 5:
                return "Tax Burden";
            case 6:
                return "Gov. Spending";
            case 7:
                return "Fiscal Health";
            case 8:
                return "Business Freedom";
            case 9:
                return "Labor Freedom";
            case 10:
                return "Monetary Freedom";
            case 11:
                return "Trade Freedom";
            case 12:
                return "Investment Freedom";
            case 13:
                return "Financial Freedom";
            default:
                return "Unknown";
        }
    }

    public String[] getCategories() {
        return categories;
    }

    /**
     * prompts the user to choose the sort order
     *
     * @param sc scanner
     * @return true for ascending, false for descending
     */
    public boolean setAscOrDsc(Scanner sc) {
        System.out.print("Enter 'A' to sort in ascending order or 'D' to sort in descending order: ");
        while (true) {
            String input = sc.next().trim().toUpperCase();
            if (input.equals("A")) return true;
            if (input.equals("D")) return false;
            System.out.print("Invalid input. Please enter 'A' or 'D': ");
        }
    }

    /**
     *
     * @param sc  reads user input
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return valid integer in range
     */
    private int getValidInt(Scanner sc, int min, int max){
        while(true){
            try{
                int val = Integer.parseInt(sc.next().trim());
                if(val >= min && val <= max) return val;
                System.out.print("Invalid choice. Enter a number between " + min + " and " + max + ": ");
            } catch(NumberFormatException e){
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    /**
     * Displays a single menu of all sort options and sets sortBy based on user input.
     * Returns false if the user enters 0 to quit.
     *
     * @param sc Scanner for reading user input
     * @return false if user chose 0 (quit), true otherwise
     */
    public boolean getSortTerm(Scanner sc){
        System.out.println("\n*** Welcome to the World Economic Freedom Database ***");
        System.out.println("+ Menu of search terms to use for sorting countries +");
        System.out.println("  1: Country Name");
        System.out.println("  2: Economic Freedom Index");
        System.out.println("  3: Specific Index");
        System.out.println("  4: Search for a Country");
        System.out.print("Enter your preferred sort by term or '0' to quit: ");

        int choice = getValidInt(sc, 0, 4);
        if(choice == 0) return false;
        if(choice == 1){
            sortBy = 0;
        } else if(choice == 2){
            sortBy = 1;
        } else if(choice == 3){
            sortBy = getSpecificIndex(sc);
            if(sortBy == -1) return false;
        } else {
            sortBy = -1;
            searchCountry(sc);
        }
        return true;
    }

    /**
     * prompts the user to select the index
     * @param sc scanner
     * @return the categories corresponding code
     */
    private int getSpecificIndex(Scanner sc){
        System.out.println("\nSearch term selected specific index, please select the index value to display:");
        System.out.println("   4: Property Rights");
        System.out.println("   5: Judicial Effectiveness");
        System.out.println("   6: Government Integrity");
        System.out.println("   7: Tax Burden");
        System.out.println("   8: Government Spending");
        System.out.println("   9: Fiscal Health");
        System.out.println("  10: Business Freedom");
        System.out.println("  11: Labor Freedom");
        System.out.println("  12: Monetary Freedom");
        System.out.println("  13: Trade Freedom");
        System.out.println("  14: Investment Freedom");
        System.out.println("  15: Financial Freedom");
        System.out.print("Enter your preferred sort by index or '0' to quit: ");

        int choice = getValidInt(sc, 0, 15);
        if(choice == 0) return -1;
        if(choice < 4){
            System.out.println("Invalid choice. Please enter a number between 4 and 15.");
            return getSpecificIndex(sc);
        }
        return choice - 2;
    }
    /**
     * EXTRAAA: Prompts the user for a country name and prints all of its scores
     * @param sc scanner
     */
    public void searchCountry(Scanner sc){
        System.out.print("Enter country name to search: ");
        sc.nextLine();
        String country = sc.nextLine().trim().toLowerCase();
        boolean found = false;
        for(Country c : database){
            if(c.getName().toLowerCase().equals(country)){
                System.out.println("\n--- " + c.getName() + " ---");
                System.out.println("Overall Score:          " + c.getOverallScore());
                System.out.println("Property Rights:        " + c.getPropertyrights());
                System.out.println("Government Integrity:   " + c.getGovernmentIntegrity());
                System.out.println("Judicial Effectiveness: " + c.getJudicialEffectiveness());
                System.out.println("Tax Burden:             " + c.getTaxBurden());
                System.out.println("Government Spending:    " + c.getGovernmentSpending());
                System.out.println("Fiscal Health:          " + c.getFiscalHealth());
                System.out.println("Business Freedom:       " + c.getBusinessFreedom());
                System.out.println("Labor Freedom:          " + c.getLaborFreedom());
                System.out.println("Monetary Freedom:       " + c.getMonetaryFreedom());
                System.out.println("Trade Freedom:          " + c.getTradeFreedom());
                System.out.println("Investment Freedom:     " + c.getInvestmentFreedom());
                System.out.println("Financial Freedom:      " + c.getFinancialFreedom());
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Country \"" + country + "\" not found.");
    }
    /**
     * Sorts the database Arraylist using our Mergesort
     */
    public void sortDatabase() {
        MergeSort.sort(database, myComparator);

    }

    /**
     * Main method, loads databse, prompts user, and sorts based on criteria
     * @param args command line arguments
     */
    public static void main(String[] args) {
        EconomicDatabase db = new EconomicDatabase();
        db.populateDatabase();

        Scanner sc = new Scanner(System.in);
        while(db.getSortTerm(sc)){
            if(db.sortBy == -1) continue;
            boolean asc = db.setAscOrDsc(sc);
            db.myComparator = new CountryComparator(asc, db.sortBy);
            db.sortDatabase();
            db.printDatabase();
        }

        System.out.println("Goodbye!");
        sc.close();
    }


}
