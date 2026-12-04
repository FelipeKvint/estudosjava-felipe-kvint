/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package resolucaodosistema;

import java.awt.Dimension;
import java.awt.Toolkit;

/**
 *
 * @author Pichau
 */
public class ResolucaoDoSistema {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Dimension tela = Toolkit.getDefaultToolkit().getScreenSize();
        System.out.println("A resolução da tela é ;");
        System.out.println(tela.width + "x" + tela.height);
    }
    
}
