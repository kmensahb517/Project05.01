import java.util.ArrayList;

public class MergeSort {
    private static ArrayList<Country> temp;
    private static CountryComparator comp;

    /**
     *
     * @param al The ArrayList of Country objects
     * @param cc The CountryComparator category and asc/desc
     */
    private static void sort(ArrayList<Country> al, CountryComparator cc){
        comp = cc;
        int n = al.size();
        temp = new ArrayList<>();
        for(int x = 0; x < al.size(); x++){
            temp.add(null);
        }
        recursiveSort(al, 0, n-1);

    }

    private static void recursiveSort(ArrayList<Country> al, int from, int to){
        if(to - from > 2){ //base case 1 or 2 elements
            if(to > from && comp.compare(al.get(from), al.get(to)) < 0){
                //swap al.get(to) and al.get(from)
                Country temp = al.set(to, al.get(from));
                al.set(from, temp);
            }
            else{
                int middle = (from + to) / 2;
                recursiveSort(al, from, middle);
                recursiveSort(al, middle+1, to);
                merge(al, from, middle, to);
            }
        }
    }
    private static void merge(ArrayList<Country> al, int from, int middle, int to){
        int i = from;
        int j = middle + 1;
        int k = from;
        while(i <= middle && j <= to){
            if(comp.compare(al.get(i), al.get(j)) < 0){
                temp.set(k, al.get(i++));
            }
            else {
                temp.set(k, al.get(j++));
            }
            k++;
        }
        while(i <= middle){
            temp.set(k, al.get(i));
            i++; k++;
        }
        while(j <= to){
            temp.set(k, al.get(j));
            j++; k++;
        }
       for(k = from; k <= to; k++){
           al.set(k, temp.get(k));
       }
    }


}
