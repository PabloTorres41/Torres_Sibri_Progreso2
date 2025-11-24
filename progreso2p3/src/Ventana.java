import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {

    private InventarioProductos inventario;
    private JPanel panel1;
    private JTabbedPane tabbedPane1;
    private JSpinner spnId;
    private JList list1;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JButton btnId;
    private JButton btnBuscar;
    private JList list2;
    private JButton btnOrdenarId;
    private JButton btnOrdenarPrecio;

    public Ventana(){
        inventario=new InventarioProductos();

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int)spnId.getValue();
                String nombre= txtNombre.getText();
                double precio;
                try {
                    precio=Double.parseDouble(txtPrecio.getText());
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Precio invalido");
                    return;
                }
                Producto nuevo=new Producto(id,nombre,precio);
                if(!inventario.agregarProducto(nuevo)){
                    JOptionPane.showMessageDialog(null, "ID repetido no se agrego");
                } else{
                    JOptionPane.showMessageDialog(null, "Producto Agregado");
                    actualizarLista();
                }
            }
        });
        btnId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        });
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });

        btnOrdenarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
