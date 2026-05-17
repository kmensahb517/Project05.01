import java.util.Comparator;

public class CountryComparator  implements Comparator<Country> {
    private boolean asc;
    private int category;

    /* CODE CATEGORIES:
    0 = name
    1 = overall score
    2 = property rights
    3 = government integrity
    etc
     */

    /**
     * Contrsuctor for CountryComparator
     * @param a true if ascending
     * @param cat category to sort by
     */
    public CountryComparator(boolean a, int cat){
        asc = a;
        category = cat;
    }

    /**
     * @param c1 first country
     * @param c2 second country
     * @return sign based on comparison
     */
    public int compare(Country c1, Country c2){
        int diff = 0;
        Double d1 = 0., d2 = 0.;
        if(category == 0){
            diff = c1.compareTo(c2);
        }
        else if(category == 1){
             d1 = c1.getOverallScore();
             d2 = c2.getOverallScore();
             diff = d1.compareTo(d2);
        }
        else if(category == 2){
            d1 = c1.getPropertyrights();
            d2 = c2.getPropertyrights();
            diff = d1.compareTo(d2);
        }
        else if(category == 3){
            d1 = c1.getGovernmentIntegrity();
            d2 = c2.getGovernmentIntegrity();
            diff = d1.compareTo(d2);
        }
        else if(category == 4){
            d1 = c1.getJudicialEffectiveness();
            d2 = c2.getJudicialEffectiveness();
            diff = d1.compareTo(d2);
        }
        else if(category == 5){
            d1 = c1.getTaxBurden();
            d2 = c2.getTaxBurden();
            diff = d1.compareTo(d2);
        }
        else if(category == 6){
            d1 = c1.getGovernmentSpending();
            d2 = c2.getGovernmentSpending();
            diff = d1.compareTo(d2);
        }
        else if(category == 7){
            d1 = c1.getFiscalHealth();
            d2 = c2.getFiscalHealth();
            diff = d1.compareTo(d2);
        }
        else if(category == 8){
            d1 = c1.getBusinessFreedom();
            d2 = c2.getBusinessFreedom();
            diff = d1.compareTo(d2);
        }
        else if(category == 9){
            d1 = c1.getLaborFreedom();
            d2 = c2.getLaborFreedom();
            diff = d1.compareTo(d2);
        }
        else if(category == 10){
            d1 = c1.getMonetaryFreedom();
            d2 = c2.getMonetaryFreedom();
            diff = d1.compareTo(d2);
        }
        else if(category == 11){
            d1 = c1.getTradeFreedom();
            d2 = c2.getTradeFreedom();
            diff = d1.compareTo(d2);
        }
        else if(category == 12){
            d1 = c1.getInvestmentFreedom();
            d2 = c2.getInvestmentFreedom();
            diff = d1.compareTo(d2);
        }
        else if(category == 13){
            d1 = c1.getFinancialFreedom();
            d2 = c2.getFinancialFreedom();
            diff = d1.compareTo(d2);
        }
        return (asc) ? diff : -diff;
    }
}
