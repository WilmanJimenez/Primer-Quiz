/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package primerquiz;

import javax.swing.JOptionPane;

/**
 *
 * @author Wilman
 */
public class PrimerQuiz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*Una empresa necesita determinar el monto total que debe pagar a la Caja
Costarricense del Seguro Social (CCSS), al gobierno por el impuesto al salario y a la
asociación de la empresa. Para esto, se requiere un programa que calcule dicho
monto basado en el salario para un empleado especifico. El programa debe solicitar
el nombre de la persona y el apellido por separado, el salario individual y calcular el
monto total a pagar aplicando los siguientes rubros:
- Seguro de Enfermedad y Maternidad (SEM) CCSS al 9.25% del salario.
- Invalidez, Vejez y Muerte (IVM) CCSS al 5.08% del salario.
- Impuesto al salario (Gobierno):
0 % Debajo de ₡922.000,00
10%: Sobre el exceso de ₡922.000, hasta ₡1.352.000
15%: Sobre el exceso de ₡1.352.000, hasta ₡2.373.000
20%: Sobre el exceso de ₡2.373.000, Superior

*/
      
        
        
        String nombre = JOptionPane.showInputDialog("Digite su nombre");
        String apellido1 = JOptionPane.showInputDialog("Digite su primer apellido");
        String apellido2 = JOptionPane.showInputDialog("Digite su segundo apellido");

        double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite su salario"));
        double seguro = (salario * 9.25)/100;
        double salarioVerdadero = salario - seguro;
       
        
        double invalidez = (salario * 5.08)/100;
        
       
        
        salarioVerdadero = salarioVerdadero - invalidez;
        
        
        
       
        if (salario>922000) {
           double resto=salario-salarioVerdadero;
           double deduccion1 = salario*0.1;
           salarioVerdadero = salarioVerdadero-deduccion1;
        }if (salario>=1352000) {
            double resto=salario-salarioVerdadero;
            double deduccion2 = salario*0.015;
            salarioVerdadero = salarioVerdadero-deduccion2;
        }if (salario>=2373000) {
            double deduccion3 = salario*0.2;
            
            salarioVerdadero = salarioVerdadero-deduccion3;
        }
       
       double asociacion = salarioVerdadero*0.0250;
       salarioVerdadero=salarioVerdadero-asociacion;
       
       JOptionPane.showMessageDialog(null, "el salario del cliente es: "+salarioVerdadero);
        
        
        
        
        
        
    }
    
}
