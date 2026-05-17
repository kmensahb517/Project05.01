import java.io.File;
import java.util.*;

public class EconomicDatabase {
    private ArrayList<Country> database;
    private String[] categories;
    private int sortBy;
    private CountryComparator myComparator;

    public EconomicDatabase(){
        database = new ArrayList<>();
    }

    public void populateDatabase() {
        Scanner in = null;
        try {
            in = new Scanner(new File("data/IEF_2026_data.csv"));
            //populate the categories for each country for menu use
            if(in.hasNextLine()){
                categories = in.nextLine().split(",");
                System.out.println("DEBUG: " + Arrays.toString(categories));
            }
            String[] temp;
            while(in.hasNextLine()){
                temp = in.nextLine().split(",");
                database.add(new Country(temp[0], Double.parseDouble(temp[2]), Double.parseDouble(temp[3]), Double.parseDouble(temp[4]), Double.parseDouble(temp[5]), Double.parseDouble(temp[6]), Double.parseDouble(temp[7]), Double.parseDouble(temp[8]), Double.parseDouble(temp[9]), Double.parseDouble(temp[10]), Double.parseDouble(temp[11]), Double.parseDouble(temp[12]), Double.parseDouble(temp[13]), Double.parseDouble(temp[14])));
            }
            in.close();
        }

        catch(Exception e){
            e.printStackTrace();
        }

    }

    public void printDatabase(){
        for(Country c : database){
            System.out.println(c);
        }
    }
    public static void main(String[] args) {
        EconomicDatabase db = new EconomicDatabase();
        db.populateDatabase();

        db.s
        db.sortDatabse();
    }

    public void sortDatabse()   {
        MergeSort.sort(database, new CountryComparator(false, Comparator.comparingDouble(Country:: getInvestmentFreedom)));
    }

    public String[] getCategories() {
        return categories;
    }
}
