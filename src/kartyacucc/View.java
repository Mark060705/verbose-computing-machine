package kartyacucc;

import java.awt.Font;
import javax.swing.JButton;

/**
 *
 * @author ammerm
 */
public class View extends javax.swing.JFrame {
    private final String EZVOLT = "Ez volt: ";
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(View.class.getName());

    

    public View() {
        initComponents();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtEzVolt.setFont(new Font("Monospaced", Font.PLAIN, 32));
        
        kurvaJTextAreaMerete();
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtEzVolt = new javax.swing.JTextArea();
        btnU = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        btn1.setText("1.");
        btn1.setMaximumSize(new java.awt.Dimension(120, 65));
        btn1.setMinimumSize(new java.awt.Dimension(120, 65));

        btn2.setText("2.");
        btn2.setMaximumSize(new java.awt.Dimension(112, 65));
        btn2.setMinimumSize(new java.awt.Dimension(112, 65));

        btn3.setText("3.");
        btn3.setMaximumSize(new java.awt.Dimension(120, 65));
        btn3.setMinimumSize(new java.awt.Dimension(120, 65));

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        txt.setEditable(false);
        txt.setColumns(20);
        txt.setRows(5);
        jScrollPane1.setViewportView(txt);

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtEzVolt.setEditable(false);
        txtEzVolt.setColumns(20);
        txtEzVolt.setRows(5);
        txtEzVolt.setText("Ez volt: ");
        txtEzVolt.setMaximumSize(new java.awt.Dimension(232, 20));
        txtEzVolt.setMinimumSize(new java.awt.Dimension(232, 20));
        txtEzVolt.setPreferredSize(new java.awt.Dimension(232, 20));
        jScrollPane2.setViewportView(txtEzVolt);

        btnU.setText("Újra");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn2, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btn3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnU, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn1, javax.swing.GroupLayout.DEFAULT_SIZE, 65, Short.MAX_VALUE)
                    .addComponent(btn3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnU)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    public JButton getBtn1() {
        return btn1;
    }

    
    
    public JButton getBtn2() {
        return btn2;
    }

    
    
    public JButton getBtn3() {
        return btn3;
    }

    
    
    public JButton getBtnU() {
        return btnU;
    }
    
    
    
    public void megjelenit(String sz){
        txt.setText(sz);
    }
   
    
    
    public void megjelenitEzVolt(String sz){
        txtEzVolt.setText(EZVOLT + sz);
    }
    
    
    
    private void kurvaJTextAreaMerete(){
        txtEzVolt.setSize(232, 20);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn2;
    private javax.swing.JButton btn3;
    private javax.swing.JButton btnU;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt;
    private javax.swing.JTextArea txtEzVolt;
    // End of variables declaration//GEN-END:variables
}
