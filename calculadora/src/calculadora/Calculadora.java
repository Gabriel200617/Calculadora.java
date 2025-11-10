/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package calculadora;
import javax.swing.JButton;


/**
 *
 * @author 015.509576
 */
public class Calculadora extends javax.swing.JFrame {
     
   double p1=0, p2=0, res=0, vm=0;
   int mm=0;
   String vv="0", simb="", vmem = "0";
   boolean vvirgula=false;
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Calculadora.class.getName());

    /**
     * Creates new form Calculadora1
     */
    public Calculadora() {
        initComponents();
    }
    
    public void visor(JButton botao){
        if (!(vv.equals("0"))){
            vv+=botao.getText();
            visor.setText(vv);
        } else {
            vv=botao.getText();
            visor.setText(vv);
        }
    }
    
    
    public void menosmais(){
        if (mm==0){
        visor.setText("-" + vv);
        mm = 1;
        }else{
            visor.setText(vv);
            mm=0;
        }
    } 
     
   public void raizQuadrada(){
        if (!(vv.equals("0"))){            
            visorTop.setText("Sqrt("+vv+")");        
            vv=substituirVirgula(vv);
            p1=Double.parseDouble(vv);
            p1=Math.sqrt(p1);
            vv=String.valueOf(p1); 
            vv=substituirPonto(vv);             
            if (vv.substring(vv.length()-2).equals(",0")){
                visor.setText(vv.substring(0,vv.length()-2));
            }else{
                visor.setText(vv); 
            }         
        }else{
            visorTop.setText("√(0)");        
        }
    }
    
   public void potencia(){
       if(!(vv.equals("0"))) {
           visorTop.setText("Sqrt("+vv+")");
           vv=substituirVirgula(vv);
           p1=Double.parseDouble(vv);
           p1*=p1;
           vv=String.valueOf(p1);
           vv=substituirPonto(vv);
           if (vv.substring(vv.length()-2).equals(",0")) {
               visor.setText(vv.substring(0,vv.length()-2));
           }else{
               visor.setText(vv);
           }
       }else{
           visor.setText("Sqrt(0)");
       }
   }
   
   public void umx(){
       if(!(vv.equals("0"))) {
        vv=substituirVirgula(vv);
        p1=Double.parseDouble(vv);
        p1=1/p1;
        vv=String.valueOf(p1);
        vv=substituirPonto(vv);
        if (vv.substring(vv.length()-2).equals(",0")) {
               visor.setText(vv.substring(0,vv.length()-2));
           }else{
               visor.setText(vv);
           }
        }else{
           visorTop.setText("1/{0}");
           visor.setText("Não é possivel dividir por zero");
       } 
   }
   
   public void backspace(){
       if(vv.substring(vv.length()-1).equals(",")) vvirgula=false;
       vv= vv.substring(0,vv.length()-1);
       if(!(vv.length()==0)) {
           visor.setText(vv);
       }else{
           visor.setText("0");
           vvirgula=false;
       }
   }
   
   public void porcentagem(){
       if(p1==0){
           visor.setText("0");
       }else{
           vv=substituirVirgula(vv);
           p2=Double.parseDouble(vv);
           switch(simb){
               case "+":{
                  p2=p2/100*p1;
                  break;
               }
               case "-":{
                  p2=p2/100*p1;
                  break;
               }
               case "x":{
                   p2=p2/100;
                   break;
               }
           }
           vv=String.valueOf(p2);
           vv=substituirPonto(vv);
           //visorTop.setText(visor);
           visor.setText(vv);
       }
   }
   
    public String substituirVirgula(String v) {
        return v.replace(',', '.');
    }
    
    public String substituirPonto(String v) {
        return v.replace('.', ',');
    }
    
    public void simbolo (String sim, String v) {
        visorTop.setText(vv+" "+simb);
        vv = substituirVirgula(vv);
        p1 = Double.parseDouble(vv);
        vv = "";
        vvirgula = false;
    }

    public void operacao (String vvisor, String simbolo) {
        visorTop.setText(visorTop.getText()+ vv +"=");
        vv= substituirVirgula(vv);
        p2= Double.parseDouble(vv);
        switch (simbolo) {
            case "+": {
                res=p1+p2;
                break;
               }
                case "-":{
                res=p1-p2;
                break;
            }
                case "x":{
                res=p1*p2;
                break;
            }
                case "÷":{
                res=p1/p2;
                break;
            }
          }
            vv=String.valueOf(res);
            vv=substituirPonto(vv);
            if(vv.substring(vv.length()-2).equals(",0")){
                visor.setText(vv.substring(0,vv.length()-2));
            }else {
                visor.setText(vv);
            }
            p1=res;
            p2=0;
        }
   
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bporc = new javax.swing.JButton();
        bce = new javax.swing.JButton();
        bc = new javax.swing.JButton();
        bmmenos = new javax.swing.JButton();
        bfrac = new javax.swing.JButton();
        bpot = new javax.swing.JButton();
        braiz = new javax.swing.JButton();
        bdiv = new javax.swing.JButton();
        b7 = new javax.swing.JButton();
        b8 = new javax.swing.JButton();
        b9 = new javax.swing.JButton();
        bmut = new javax.swing.JButton();
        bmenos = new javax.swing.JButton();
        b4 = new javax.swing.JButton();
        b1 = new javax.swing.JButton();
        bmais = new javax.swing.JButton();
        bvirgula = new javax.swing.JButton();
        b0 = new javax.swing.JButton();
        bmaismenos = new javax.swing.JButton();
        bigual = new javax.swing.JButton();
        b5 = new javax.swing.JButton();
        b6 = new javax.swing.JButton();
        b2 = new javax.swing.JButton();
        b3 = new javax.swing.JButton();
        visor = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        visorTop = new javax.swing.JLabel();
        bdelete1 = new javax.swing.JButton();
        bmc1 = new javax.swing.JButton();
        bmr1 = new javax.swing.JButton();
        bms1 = new javax.swing.JButton();
        bmmais1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bporc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bporc.setText("%");
        bporc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bporcActionPerformed(evt);
            }
        });
        getContentPane().add(bporc, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 70, 50));

        bce.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bce.setText("CE");
        bce.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bceActionPerformed(evt);
            }
        });
        getContentPane().add(bce, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 140, 70, 50));

        bc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bc.setText("C");
        bc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bcActionPerformed(evt);
            }
        });
        getContentPane().add(bc, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 70, 50));

        bmmenos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bmmenos.setText("M-");
        bmmenos.setMaximumSize(new java.awt.Dimension(23, 23));
        bmmenos.setMinimumSize(new java.awt.Dimension(23, 23));
        bmmenos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmmenosActionPerformed(evt);
            }
        });
        getContentPane().add(bmmenos, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 80, 50, 50));

        bfrac.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bfrac.setText("1/x");
        bfrac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bfracActionPerformed(evt);
            }
        });
        getContentPane().add(bfrac, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 70, 50));

        bpot.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bpot.setText("x²");
        bpot.setToolTipText("");
        bpot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bpotActionPerformed(evt);
            }
        });
        getContentPane().add(bpot, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 190, 70, 50));

        braiz.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        braiz.setText("²√x");
        braiz.setToolTipText("");
        braiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                braizActionPerformed(evt);
            }
        });
        getContentPane().add(braiz, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 190, 70, 50));

        bdiv.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bdiv.setText("÷");
        bdiv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bdivActionPerformed(evt);
            }
        });
        getContentPane().add(bdiv, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 190, 70, 50));

        b7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b7.setText("7");
        b7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b7ActionPerformed(evt);
            }
        });
        getContentPane().add(b7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 70, 50));

        b8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b8.setText("8");
        b8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b8ActionPerformed(evt);
            }
        });
        getContentPane().add(b8, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 240, 70, 50));

        b9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b9.setText("9");
        b9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b9ActionPerformed(evt);
            }
        });
        getContentPane().add(b9, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 70, 50));

        bmut.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bmut.setText("x");
        bmut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmutActionPerformed(evt);
            }
        });
        getContentPane().add(bmut, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 240, 70, 50));

        bmenos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bmenos.setText("-");
        bmenos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmenosActionPerformed(evt);
            }
        });
        getContentPane().add(bmenos, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 290, 70, 50));

        b4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b4.setText("4");
        b4.setToolTipText("");
        b4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b4ActionPerformed(evt);
            }
        });
        getContentPane().add(b4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 70, 50));

        b1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b1.setText("1");
        b1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b1ActionPerformed(evt);
            }
        });
        getContentPane().add(b1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 70, 50));

        bmais.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bmais.setText("+");
        bmais.setToolTipText("");
        bmais.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmaisActionPerformed(evt);
            }
        });
        getContentPane().add(bmais, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 340, 70, 50));

        bvirgula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bvirgula.setText(",");
        bvirgula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bvirgulaActionPerformed(evt);
            }
        });
        getContentPane().add(bvirgula, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 390, 70, 50));

        b0.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b0.setText("0");
        b0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b0ActionPerformed(evt);
            }
        });
        getContentPane().add(b0, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 390, 70, 50));

        bmaismenos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bmaismenos.setText("+/-");
        bmaismenos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmaismenosActionPerformed(evt);
            }
        });
        getContentPane().add(bmaismenos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 70, 50));

        bigual.setBackground(new java.awt.Color(0, 153, 255));
        bigual.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bigual.setForeground(new java.awt.Color(255, 255, 255));
        bigual.setText("=");
        bigual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bigualActionPerformed(evt);
            }
        });
        getContentPane().add(bigual, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, 70, 50));

        b5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b5.setText("5");
        b5.setToolTipText("");
        b5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b5ActionPerformed(evt);
            }
        });
        getContentPane().add(b5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 290, 70, 50));

        b6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b6.setText("6");
        b6.setToolTipText("");
        b6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b6ActionPerformed(evt);
            }
        });
        getContentPane().add(b6, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 290, 70, 50));

        b2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b2.setText("2");
        b2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b2ActionPerformed(evt);
            }
        });
        getContentPane().add(b2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 340, 70, 50));

        b3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b3.setText("3");
        b3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b3ActionPerformed(evt);
            }
        });
        getContentPane().add(b3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 70, 50));

        visor.setBackground(new java.awt.Color(255, 255, 255));
        visor.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        visor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        visor.setText("0");
        visor.setToolTipText("");
        visor.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        getContentPane().add(visor, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 20, 310, 50));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, -20, -1, -1));

        visorTop.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        visorTop.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(visorTop, new org.netbeans.lib.awtextra.AbsoluteConstraints(277, 6, 40, 20));

        bdelete1.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        bdelete1.setMaximumSize(new java.awt.Dimension(23, 23));
        bdelete1.setMinimumSize(new java.awt.Dimension(23, 23));
        bdelete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bdelete1ActionPerformed(evt);
            }
        });
        getContentPane().add(bdelete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, 70, 50));

        bmc1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bmc1.setText("MC");
        bmc1.setEnabled(false);
        bmc1.setMaximumSize(new java.awt.Dimension(23, 23));
        bmc1.setMinimumSize(new java.awt.Dimension(23, 23));
        bmc1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmc1ActionPerformed(evt);
            }
        });
        getContentPane().add(bmc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 60, 50));

        bmr1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bmr1.setText("MR");
        bmr1.setEnabled(false);
        bmr1.setMaximumSize(new java.awt.Dimension(23, 23));
        bmr1.setMinimumSize(new java.awt.Dimension(23, 23));
        bmr1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmr1ActionPerformed(evt);
            }
        });
        getContentPane().add(bmr1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, 60, 50));

        bms1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bms1.setText("MS");
        bms1.setMaximumSize(new java.awt.Dimension(23, 23));
        bms1.setMinimumSize(new java.awt.Dimension(23, 23));
        bms1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bms1ActionPerformed(evt);
            }
        });
        getContentPane().add(bms1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 60, 50));

        bmmais1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bmmais1.setText("M+");
        bmmais1.setMaximumSize(new java.awt.Dimension(23, 23));
        bmmais1.setMinimumSize(new java.awt.Dimension(23, 23));
        bmmais1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmmais1ActionPerformed(evt);
            }
        });
        getContentPane().add(bmmais1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 60, 50));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bporcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bporcActionPerformed
        porcentagem();
    }//GEN-LAST:event_bporcActionPerformed

    private void bceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bceActionPerformed
        vv="0";
        visor.setText("0");
    }//GEN-LAST:event_bceActionPerformed

    private void bcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcActionPerformed
        // TODO add your handling code here:
        vv="0";
        visorTop.setText("");
        visor.setText("0");
        vvirgula=false;
    }//GEN-LAST:event_bcActionPerformed

    private void bmmenosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmmenosActionPerformed
        if(vmem.equals("0")){
            vv ="-"+substituirVirgula(visor.getText());
            vmem=vv;
            vv="0";
            vvirgula=false;
            bmc1.setEnabled(true);
            bmr1.setEnabled(true);
        } else{
            vv=substituirVirgula(vv);
            vm=Double.parseDouble(vmem);
            vm=vm-Double.parseDouble(vv);
            vmem=String.valueOf(vm);
        }
    }//GEN-LAST:event_bmmenosActionPerformed

    private void bfracActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bfracActionPerformed
        umx();
    }//GEN-LAST:event_bfracActionPerformed

    private void bpotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bpotActionPerformed
        potencia();
    }//GEN-LAST:event_bpotActionPerformed

    private void braizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_braizActionPerformed
        // TODO add your handling code here:
        raizQuadrada();
    }//GEN-LAST:event_braizActionPerformed

    private void bdivActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdivActionPerformed
        simb = bdiv.getText();
        vv = visor.getText();
        simbolo(simb,vv);
    }//GEN-LAST:event_bdivActionPerformed

    private void b7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b7ActionPerformed
        // TODO add your handling code here:
        visor(b7);
    }//GEN-LAST:event_b7ActionPerformed

    private void b8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b8ActionPerformed
        // TODO add your handling code here:
        visor(b8);
    }//GEN-LAST:event_b8ActionPerformed

    private void b9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b9ActionPerformed
        // TODO add your handling code here:
        visor(b9);
    }//GEN-LAST:event_b9ActionPerformed

    private void bmutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmutActionPerformed
        simb = bmut.getText();
        vv = visor.getText();
        simbolo(simb,vv);
    }//GEN-LAST:event_bmutActionPerformed

    private void bmenosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmenosActionPerformed
        simb = bmenos.getText();
        vv = visor.getText();
        simbolo(simb,vv);
    }//GEN-LAST:event_bmenosActionPerformed

    private void b4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b4ActionPerformed
        // TODO add your handling code here:
        visor(b4);
    }//GEN-LAST:event_b4ActionPerformed

    private void b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b1ActionPerformed
        // TODO add your handling code here:
        visor(b1);
    }//GEN-LAST:event_b1ActionPerformed

    private void bmaisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmaisActionPerformed
        simb = bmais.getText();
        vv = visor.getText();
        simbolo(simb,vv);
        
    }//GEN-LAST:event_bmaisActionPerformed

    private void bvirgulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bvirgulaActionPerformed
        // TODO add your handling code here:
        if(vvirgula==false){
            vv=visor.getText()+",";
            visor.setText(vv);
            vvirgula=true;
        }
    }//GEN-LAST:event_bvirgulaActionPerformed

    private void b0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b0ActionPerformed
        // TODO add your handling code here:
        visor(b0);
    }//GEN-LAST:event_b0ActionPerformed

    private void bmaismenosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmaismenosActionPerformed
        // TODO add your handling code here:
        menosmais();
    }//GEN-LAST:event_bmaismenosActionPerformed

    private void bigualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bigualActionPerformed
         operacao(vv,simb);
         simb=bigual.getText();
         vvirgula = false;
         vv="";
    }//GEN-LAST:event_bigualActionPerformed

    private void b5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b5ActionPerformed
        // TODO add your handling code here:
        visor(b5);
    }//GEN-LAST:event_b5ActionPerformed

    private void b6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b6ActionPerformed
        // TODO add your handling code here:
        visor(b6);
    }//GEN-LAST:event_b6ActionPerformed

    private void b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b2ActionPerformed
        // TODO add your handling code here:
        visor(b2);
    }//GEN-LAST:event_b2ActionPerformed

    private void b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b3ActionPerformed
        // TODO add your handling code here:
        visor(b3);
    }//GEN-LAST:event_b3ActionPerformed

    private void bdelete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdelete1ActionPerformed
        if(simb.equals("=")) visorTop.setText("");
        backspace();
    }//GEN-LAST:event_bdelete1ActionPerformed

    private void bmc1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmc1ActionPerformed
       vmem="0";
       vvirgula=false;
       bmc1.setEnabled(false);
       bmr1.setEnabled(false);
    }//GEN-LAST:event_bmc1ActionPerformed

    private void bmr1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmr1ActionPerformed
        
        vv=substituirPonto(vmem);
        if(vv.substring(vv.length()-2).equals(",0")){
                visor.setText(vv.substring(0,vv.length()-2));
            }else {
                visor.setText(vv);
            }
        vv="0";
        vvirgula=false;
    }//GEN-LAST:event_bmr1ActionPerformed

    private void bms1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bms1ActionPerformed
       vv = substituirVirgula(visor.getText());
       vmem=vv;
       vv="0";
       vvirgula=false;
       bmc1.setEnabled(true);
       bmr1.setEnabled(true);
    }//GEN-LAST:event_bms1ActionPerformed

    private void bmmais1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmmais1ActionPerformed
        if(vmem.equals("0")){
            vv = substituirVirgula(visor.getText());
            vmem=vv;
            vv="0";
            vvirgula=false;
            bmc1.setEnabled(true);
            bmr1.setEnabled(true);
        } else{
            vv=substituirVirgula(vv);
            vm=Double.parseDouble(vmem);
            vm=vm+Double.parseDouble(vv);
            vmem=String.valueOf(vm);
        }
    }//GEN-LAST:event_bmmais1ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Calculadora().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b0;
    private javax.swing.JButton b1;
    private javax.swing.JButton b2;
    private javax.swing.JButton b3;
    private javax.swing.JButton b4;
    private javax.swing.JButton b5;
    private javax.swing.JButton b6;
    private javax.swing.JButton b7;
    private javax.swing.JButton b8;
    private javax.swing.JButton b9;
    private javax.swing.JButton bc;
    private javax.swing.JButton bce;
    private javax.swing.JButton bdelete1;
    private javax.swing.JButton bdiv;
    private javax.swing.JButton bfrac;
    private javax.swing.JButton bigual;
    private javax.swing.JButton bmais;
    private javax.swing.JButton bmaismenos;
    private javax.swing.JButton bmc1;
    private javax.swing.JButton bmenos;
    private javax.swing.JButton bmmais1;
    private javax.swing.JButton bmmenos;
    private javax.swing.JButton bmr1;
    private javax.swing.JButton bms1;
    private javax.swing.JButton bmut;
    private javax.swing.JButton bporc;
    private javax.swing.JButton bpot;
    private javax.swing.JButton braiz;
    private javax.swing.JButton bvirgula;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel visor;
    private javax.swing.JLabel visorTop;
    // End of variables declaration//GEN-END:variables
}
