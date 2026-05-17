
public class Country implements Comparable<Country>{
    private String name;
    private double overallScore, propertyrights,governmentIntegrity,judicialEffectiveness,taxBurden,governmentSpending,fiscalHealth,businessFreedom,laborFreedom,monetaryFreedom,tradeFreedom,investmentFreedom,financialFreedom;

    /**
     * Constructor for class Country
     * @param n name
     * @param os overall score
     * @param pr property rights
     * @param gi gov integrity
     * @param je judicial effectiveness
     * @param tb tax burden
     * @param gs government spending
     * @param fh fiscal health
     * @param bf business freedom
     * @param lf labor freedom
     * @param mf monetary freedom
     * @param tf trade freedom
     * @param inf investment freedom
     * @param ff financial freedom
     */
    public Country(String n, double os, double pr, double gi, double je, double tb, double gs, double fh, double bf, double lf, double mf, double tf, double inf, double ff){
        name = n;
        overallScore = os;
        propertyrights = pr;
        governmentIntegrity = gi;
        judicialEffectiveness = je;
        taxBurden = tb;
        governmentSpending = gs;
        fiscalHealth = fh;
        businessFreedom = bf;
        laborFreedom = lf;
        monetaryFreedom = mf;
        tradeFreedom = tf;
        investmentFreedom = inf;
        financialFreedom = ff;
    }

    /**
     *
     * @return name
     */
    public String getName() {
        return name;
    }
    /**
     *
     * @return overall score
     */
    public double getOverallScore() {
        return overallScore;
    }
    /**
     *
     * @return property rights
     */
    public double getPropertyrights() {
        return propertyrights;
    }
    /**
     *
     * @return government integrity
     */
    public double getGovernmentIntegrity() {
        return governmentIntegrity;
    }
    /**
     *
     * @return judicial effectiveness
     */
    public double getJudicialEffectiveness() {
        return judicialEffectiveness;
    }
    /**
     *
     * @return tax burden
     */
    public double getTaxBurden() {
        return taxBurden;
    }
    /**
     *
     * @return government spending
     */
    public double getGovernmentSpending() {
        return governmentSpending;
    }
    /**
     *
     * @return fiscal health
     */
    public double getFiscalHealth() {
        return fiscalHealth;
    }
    /**
     *
     * @return business freedom
     */
    public double getBusinessFreedom() {
        return businessFreedom;
    }
    /**
     *
     * @return labor freedom
     */
    public double getLaborFreedom() {
        return laborFreedom;
    }
    /**
     *
     * @return monetary freedom
     */
    public double getMonetaryFreedom() {
        return monetaryFreedom;
    }
    /**
     *
     * @return trade freedom
     */
    public double getTradeFreedom() {
        return tradeFreedom;
    }
    /**
     *
     * @return investment freedom
     */
    public double getInvestmentFreedom() {
        return investmentFreedom;
    }
    /**
     *
     * @return financial freedom
     */
    public double getFinancialFreedom() {
        return financialFreedom;
    }

    public int compareTo(Country other) {
        return this.name.compareTo(other.name);
    }

    /**
     *
     * @return name and overall score
     */
    public String toString(){
        return name + "\t| Overall Rating: " + overallScore;
    }

    /**
     *
     * @param categoryCode the sort category code
     * @param categoryName name of that category
     * @return name, category label, and value for that category
     */
    public String toDisplayString(int categoryCode, String categoryName){
        double value;
        switch(categoryCode){
            case 0:  return name + "\t| " + categoryName + ": " + overallScore;
            case 1:  value = overallScore; break;
            case 2:  value = propertyrights; break;
            case 3:  value = governmentIntegrity; break;
            case 4:  value = judicialEffectiveness; break;
            case 5:  value = taxBurden; break;
            case 6:  value = governmentSpending; break;
            case 7:  value = fiscalHealth; break;
            case 8:  value = businessFreedom; break;
            case 9:  value = laborFreedom; break;
            case 10: value = monetaryFreedom; break;
            case 11: value = tradeFreedom; break;
            case 12: value = investmentFreedom; break;
            case 13: value = financialFreedom; break;
            default: value = overallScore;
        }
        return name + "\t| " + categoryName + ": " + value;
    }
}

