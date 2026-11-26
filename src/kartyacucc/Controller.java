package kartyacucc;

import javax.swing.SwingUtilities;

/**
 *
 * @author ammerm
 */
public class Controller {
    
    private View v;
    private Kartyacucc k;
    
    private int x = 0;
    
    public Controller() {
        k = new Kartyacucc();
                
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                v = new View();
                v.setVisible(true);
              
                v.megjelenit(k.kirak());
                v.megjelenitEzVolt("");
                
                v.getBtn1().addActionListener(e -> {kor(1);});
                v.getBtn2().addActionListener(e -> {kor(2);});
                v.getBtn3().addActionListener(e -> {kor(3);});
                
                v.getBtnU().addActionListener(e -> {
                    k = new Kartyacucc();
                    
                    v.megjelenit(k.kirak());
                    v.megjelenitEzVolt("");
                    
                    x = 0;
                    
                    v.getBtn1().setEnabled(true);
                    v.getBtn2().setEnabled(true);
                    v.getBtn3().setEnabled(true);                   
                });
            }           
        });    
    }
    
    
    
    public void kor(int oszlop){
        if (x < 3){
            k.melyik(oszlop);
            v.megjelenit(k.kirak());
            
            x++;
        }
        if (x == 3){vege();}        
    }
    
    

    private void vege() {
        v.megjelenit(k.kirak());
        v.megjelenitEzVolt(k.ezVolt());
        
        v.getBtn1().setEnabled(false);
        v.getBtn2().setEnabled(false);
        v.getBtn3().setEnabled(false);
        
        x++;        
    }    
}