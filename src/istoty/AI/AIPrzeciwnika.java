package istoty.AI;

import java.util.ArrayList;

public class AIPrzeciwnika {
    public ArrayList<ArrayList<Integer>> listakrokow;
    private static final int dlugoscwykonywaniadrogi = 300;

    public AIPrzeciwnika() {
        listakrokow = new ArrayList<ArrayList<Integer>>();
    }
    public void generujtrase(int przeciwnikx,int  przeciwniky, int graczx, int graczy) {}
    public void generujtrasezwykluczeniem(int kierunekx, int kieruneky,int przeciwnikx,int  przeciwniky, int graczx, int graczy){}
    public int[] czywstrefie(int przeciwnikx, int przeciwniky, int graczx, int graczy, int ktorastrefa){
        int[] korekta = {0,0};
        return korekta;
        }
    public int getDlugoscwykonywaniadrogi() {
        return dlugoscwykonywaniadrogi;
    }
}
