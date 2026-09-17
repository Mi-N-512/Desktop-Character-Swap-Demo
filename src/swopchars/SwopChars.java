/* Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swopchars;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class SwopChars {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code 
        
        String word = "";    
        word = JOptionPane.showInputDialog("Enter word 1");
        
        String word2 = "";
        word2 = JOptionPane.showInputDialog("Enter word 2");
        
        System.out.println(word.charAt(0)+ word2.charAt(1) );
         System.out.println(word2.charAt(0)+ word.charAt(1) );
        
        
        // does not work
        
        
        
        
        
        
        
        
        
        
    }
    
}
