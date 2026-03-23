/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controller_hoadon;

import javax.swing.JDialog;
import javax.swing.JFrame;
import ui.quetmabanhang;
import ui.quetmahoadon;

/**
 *
 * @author admin
 */
public interface hoadoncontroller {
    default void showJDialog(JDialog dialog){
dialog.setLocationRelativeTo(null);
dialog.setVisible(true);
}
    
    
    default void showquetmahoadonJDialog(JFrame frame){
this.showJDialog(new quetmahoadon(frame, true));

}
    
}
