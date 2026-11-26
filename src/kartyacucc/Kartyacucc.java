package kartyacucc;

//future imports start this line

/**
 *
 * @author AmmerMárkDániel(SZF_
 */
public class Kartyacucc {
    static String[] pakli = new String[22];

    public Kartyacucc() {
        feltolt();
    }

    
    
    private void feltolt() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};
        
        int db = 0;
        
        for (String szin : szinek) {
            for (String ertek : ertekek) {
                String lap = szin + "_" + ertek;
                if(db < 21){
                    pakli[++db] = lap;
                }
            }
        }
    }

    
    
    public String kirak() {
        String szoveg = "";

        for (int i = 1; i < 22; ++i) {
            if (i % 3 == 0) {
                szoveg += pakli[i] + System.lineSeparator();
            }else {
                szoveg += String.format("%-20s", pakli[i]);}
        }

        return szoveg;
    }

    public void melyik(int oszlop) {
        kever(oszlop);        
    }

    
    
    private void kever(int oszlop) {
            String[] uj = new String[22];

            switch (oszlop) {
            case 2:
                for (int sor = 1; sor <= 7; sor++) {
                    uj[sor] = pakli[19 - (sor - 1) * 3];
                    uj[sor+7] = pakli[20 - (sor - 1) * 3];
                    uj[sor+14] = pakli[21 - (sor - 1) * 3];
                }
                break;
                
            case 1:
                for (int sor = 1; sor <= 7; sor++) {
                    uj[sor] = pakli[20 - (sor - 1) * 3];
                    uj[sor+7] = pakli[19 - (sor - 1) * 3];
                    uj[sor+14] = pakli[21 - (sor - 1) * 3];
                }
                break;
                
            case 3:
                for (int sor = 1; sor <= 7; sor++) {
                    uj[sor] = pakli[20 - (sor - 1) * 3];
                    uj[sor+7] = pakli[21 - (sor - 1) * 3];
                    uj[sor+14] = pakli[19 - (sor - 1) * 3];
                }
                break;
                
            default:
                throw new AssertionError();
            }
            
            pakli = uj;
    }
    

    
    public String ezVolt() {
        String ez = pakli[11];
        
        return ez;
    }

    public static String[] getPakli() {
        String[] copy = new String[22];
        
        for (int j = 0; j < 22; j++) {
            copy[j] = pakli[j];
        }
        
        return copy;
    }   
}
    

