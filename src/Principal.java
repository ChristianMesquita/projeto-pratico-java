
import javax.swing.SwingUtilities;
/**
 *
 * @author Luiz Merschmann
 */
public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Simulacao();
            }
        });
    }
}
