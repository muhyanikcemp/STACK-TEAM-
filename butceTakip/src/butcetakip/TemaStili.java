/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package butcetakip;

/**
 *
 * @author İnci Nisa
 */
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class TemaStili {
    public static final Color LACIVERT_KOYU = new Color(22, 33, 62);      
    public static final Color LACIVERT_ORTA = new Color(39, 57, 104);     
    public static final Color MOR_ANA = new Color(124, 93, 250);          
    public static final Color MOR_HOVER = new Color(102, 71, 232);        
    public static final Color LAVANTA_ZEMIN = new Color(244, 242, 252);   
    public static final Color LAVANTA_ACIK = new Color(235, 231, 250);     
    public static final Color LAVANTA_SATIR = new Color(249, 248, 255);   
    public static final Color SECIM_MOR = new Color(225, 217, 254);       
    public static final Color KENARLIK_MOR = new Color(212, 203, 245);    
    public static final Color SIL_KIRMIZI = new Color(225, 65, 85);       
    public static final Color SIL_HOVER = new Color(196, 48, 67);
    
    
    public static final Font FONT_UST_BASLIK=new Font("Segoe UI", Font.BOLD,20);
    public static final Font FONT_ALT_BASLIK=new Font("Segoe UI", Font.PLAIN,12);
    public static final Font FONT_KART_BASLIK= new Font("Segoe UI", Font.BOLD,14);
    public static final Font FONT_NORMAL= new Font("Segoe UI", Font.PLAIN,13);     
    public static final Font FONT_KALIN= new Font("Segoe UI", Font.BOLD,13);
    
    
    public static void butonSusle(JButton btn, Color normalRenk, Color hoverRenk){
        btn.setFont(FONT_KALIN);
        btn.setBackground(normalRenk);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8,16,8,16));
        
        btn.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btn.setBackground(hoverRenk);
                
            }
            @Override
            public void mouseExited(MouseEvent e){
                btn.setBackground(normalRenk);
                
            }
        });
    }
    
    public static void kutuSusle(JTextField txt){
        txt.setFont(FONT_NORMAL);
        txt.setBackground(Color.WHITE);
        txt.setForeground(LACIVERT_KOYU);
        txt.setCaretColor(MOR_ANA);
        txt.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(KENARLIK_MOR,1,true),
                new EmptyBorder(6,10,6,10)
        ));
    }
    
    public static void comboSusle(JComboBox<String> cmb){
        cmb.setFont(FONT_NORMAL);
        cmb.setBackground(Color.WHITE);
        cmb.setForeground(LACIVERT_KOYU);
        cmb.setBorder(new LineBorder(KENARLIK_MOR,1,true));
    }
    
    public static void sekmeHazirla(){
        UIManager.put("TabbedPane.selected", Color.WHITE);
        UIManager.put("TabbedPane.contentAreaColor", LAVANTA_ZEMIN);
        UIManager.put("TabbedPane.focus", new Color(0,0,0,0));
        UIManager.put("TabbedPane.highlight", KENARLIK_MOR);
        UIManager.put("TabbedPane.light", KENARLIK_MOR);
        UIManager.put("TabbedPane.shadow", KENARLIK_MOR);
        UIManager.put("TabbedPane.darkShadow", KENARLIK_MOR);
        UIManager.put("TabbedPane.borderHightlightColor", KENARLIK_MOR);
           
        
        //uyarı ve güncelleme pencereleri için temamız
        UIManager.put("OptionPane.background", LAVANTA_ZEMIN);
        UIManager.put("Panel.background", LAVANTA_ZEMIN); 
        UIManager.put("OptionPane.messageForeground", LACIVERT_KOYU);
        UIManager.put("OptionPane.messageFont", FONT_NORMAL);
        UIManager.put("OptionPane.buttonFont", FONT_KALIN);
        UIManager.put("OptionPane.sameSizeButtons", true);
        UIManager.put("OptionPane.border", new EmptyBorder(16,20,16,20));
        UIManager.put("Label.foreground", LACIVERT_KOYU);
        UIManager.put("Label.font", FONT_KALIN);
        
        //Türkçe buton
        UIManager.put("OptionPane.yesButtonText", "Evet");
        UIManager.put("OptionPane.noButtonText", "Hayır");
        UIManager.put("OptionPane.okButtonText", "Tamam");
        UIManager.put("OptionPane.cancelButtonText", "İptal");       

        UIManager.put("ButtonUI","javax.swing.plaf.basic.BasicButtonUI");
        UIManager.put("Button.background",LACIVERT_KOYU);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", FONT_KALIN);
        UIManager.put("Button.selecet", LACIVERT_ORTA);
        UIManager.put("Button.focus", new Color(0,0,0,0));
        UIManager.put("Button.border", new EmptyBorder(8,22,8,22));        
                
                
    }
    
    public static void sekmeSusle(JTabbedPane sekmeler){
        sekmeler.setFont(FONT_KALIN);
        sekmeler.setBackground(LAVANTA_ACIK);
        sekmeler.setForeground(LACIVERT_KOYU);
        sekmeler.setOpaque(true); 
    }
           
    public static void tabloSusle(JTable tablo, JScrollPane scrollPane){
        tablo.setFont(FONT_NORMAL);
        tablo.setRowHeight(34);
        tablo.setShowVerticalLines(false);
        tablo.setGridColor(new Color (235,231,250));
        tablo.setSelectionBackground(SECIM_MOR);
        tablo.setSelectionForeground(LACIVERT_KOYU);
        tablo.setIntercellSpacing(new Dimension(0,1));
        
        JTableHeader header= tablo.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(),38));
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value ,
                    boolean isSelected, boolean hasFocus, int row,int column){
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table ,value , isSelected , hasFocus ,row ,column);
                lbl.setBackground(LACIVERT_KOYU);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(FONT_KALIN);
                lbl.setOpaque(true);
                lbl.setBorder(new EmptyBorder(0,12,0,12));
                return lbl;
            }
    });
    
        
        tablo.setDefaultRenderer(Object.class,new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column){
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(new EmptyBorder(0,12,0,12));
                
                if(!isSelected){
                    c.setBackground(row %2== 0 ? Color.WHITE : LAVANTA_SATIR);
                    c.setForeground(LACIVERT_KOYU);
                }
                String metin =(value != null) ? value.toString(): "";
                if(metin.equalsIgnoreCase("Gelir") || metin.equalsIgnoreCase("Normal")){
                    setFont(FONT_KALIN);
                    setForeground(new Color(20,148,75));
                    
                } else if (metin.equalsIgnoreCase("Gider") || metin.equalsIgnoreCase("LİMİT AŞILDI!")){
                    setFont(FONT_KALIN);
                    setForeground(new Color(205,50,80));
                    
                } else {
                    setFont(FONT_NORMAL);
                }
                return c;
                
            }
            
        });
        
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(new LineBorder(KENARLIK_MOR,1,true));
    }
    
    public static JPanel kartPaneliOlustur(LayoutManager layout){
        JPanel panel= new JPanel(layout);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(KENARLIK_MOR,1,true),
                new EmptyBorder(12,14,12,14)
        ));
        return panel;
    }
        
            
            
            }
