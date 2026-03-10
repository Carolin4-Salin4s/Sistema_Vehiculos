public class Vehiculo{
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    static int totalVehiculos;

    public Vehiculo(){
        totalVehiculos++;
    }

    public Vehiculo(String marca,String modelo, int anio, double precio){
        this.marca=marca;
        this.modelo= modelo;
        this.anio= anio;
        this.precio=precio;
        totalVehiculos++;
    }

   public void setMarca(String marca){
    this.marca=marca;
   }

   public void setModelo(String modelo){
    this.modelo=modelo;
   }

   public void setAnio(int anio){
    this.anio=anio;
   }

   public void setPrecio(double precio){
    this.precio=precio;
   }

   public String getMarca(){
    return this.marca;
   }

   public String getModelo(){
    return this.modelo;
   }

   public int getAnio(){
    return this.anio;
   }

   public double getPrecio(){
     return this.precio;
   }

    public void mostrarInfo(){
        System.out.println("----------DATOS DEL VEHICULO---------");
        System.out.println("Marca: "+this.marca);
        System.out.println("Modelo: "+this.modelo);
        System.out.println("Fecha: "+this.anio);
        System.out.println("Precio: "+this.precio);

    }

    public void encender(){
        System.out.println("El vehiculo "+this.marca+" ha sido encendido");

    }

    public void aplicarDescuento(){
        this.precio= precio*0.9;
        System.out.println("Precio reducido 10%: "+this.precio);
    }




}