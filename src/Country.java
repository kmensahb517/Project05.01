
public class Country implements Comparable<Country>{
    private String name;
    private double overallScore, propertyrights,governmentIntegrity,judicialEffectiveness,taxBurden,governmentSpending,fiscalHealth,businessFreedom,laborFreedom,monetaryFreedom,tradeFreedom,investmentFreedom,financialFreedom;

    /**
     * Constructor for class Country
     * @param n
     * @param os
     * @param pr
     * @param gi
     * @param je
     * @param tb
     * @param gs
     * @param fh
     * @param bf
     * @param lf
     * @param mf
     * @param tf
     * @param inf
     * @param ff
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

    public String toString(){
        return name + "\t| Overall Rating: " + overallScore + ""
    }
}

