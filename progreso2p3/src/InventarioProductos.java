import java.util.ArrayList;

public class InventarioProductos {
    private ArrayList<Producto> productos;
    public InventarioProductos(){
        productos=new ArrayList<>();
        productos.add(new Producto(1, "camara", 300));
        productos.add(new Producto(2, "secador", 50));
        productos.add(new Producto(3, "cocina", 150));
        productos.add(new Producto(4, "lavadora", 600));
        productos.add(new Producto(5, "television", 1500));
    }

    public ArrayList<Producto>getProductos(){
        return productos;
    }

    public boolean existeID(int id){
        for(Producto p:productos){
            if(p.getId()==id) return true;
        }
        return false;
    }

    public boolean agregarProducto(Producto nuevo) {
        if (existeID(nuevo.getId())) {
            return false;
        }
        productos.add(nuevo);
        return true;
    }

    public void ordenarPorPrecioDesc(){
        for(int i=0;i<productos.size()-1;i++){
            for(int j=0;i<productos.size()-1-i;j++){
                if(productos.get(j).getId()>productos.get(j+1).getId()){
                    Producto tmp=productos.get(j);
                    productos.set(j,productos.get(j+1));
                    productos.set(j+1,tmp);

                }
            }
        }
    }
    public void ordenarPorId(){
        for(int i=0;i<productos.size()-1;i++){
            for(int j=0;i<productos.size()-1-i;j++){
                if(productos.get(j).getId()>productos.get(j+1).getId()){
                    Producto tmp=productos.get(j);
                    productos.set(j,productos.get(j+1));
                    productos.set(j+1,tmp);

                }
            }
        }
    }
    public Producto buscarPorId(int id){
        ordenarPorId();
        int ini=0, fin=productos.size()-1;
        while(ini<=fin){
            int mid=(ini+fin)/2;
            Producto p=productos.get(mid);
            if(p.getId()==id) return p;
            if(id<p.getId()) fin=mid-1;
            else ini=mid+1;
        } return null;
    }

    public Producto buscarPorNombre(String nombre){
        for(Producto p:productos){
            if(p.getNombre().equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }
}
