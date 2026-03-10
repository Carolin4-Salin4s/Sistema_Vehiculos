public class Main{
    public static void main(String[] args){
        PedirDatos datos = new PedirDatos();
        int opc;

        do{
            System.out.println("---------Sistema de Vehiculos----------");
            System.out.println("1._Crear Auto");
            System.out.println("2._Crear Camion");
            System.out.println("3._Mostrar total de vehiculos");
            System.out.println("4._Salir");
            opc = datos.pedirEntero("Selecciona una opcion: ");

            switch(opc){
                case 1:
                    String marcaAuto = datos.pedirCadena("Ingrese la marca del auto: ");
                    String modeloAuto = datos.pedirCadena("Ingrese el modelo del auto: ");
                    int anioAuto = datos.pedirEntero("Ingrese la fecha del auto: ");
                    double precioAuto= datos.pedirDecimal("Ingrese el precio del auto: ");
                    int puertaAuto = datos.pedirEntero("Ingrese el numero de puertas: ");
                    String combustibleAuto= datos.pedirCadena("Ingrese el tipo de combustible: ");

                    System.out.println("-------------------------------------------------");
                    Auto auto = new Auto(marcaAuto,modeloAuto, anioAuto, precioAuto,puertaAuto,combustibleAuto);
                    auto.mostrarInfo();
                    auto.encender();
                    auto.tocarClaxon();
                    auto.mostrarPuertas();
                    auto.aplicarDescuento();
                    break;
                case 2:
                    String marcaCamion = datos.pedirCadena("Ingrese la marca del Camion: ");
                    String modeloCamion = datos.pedirCadena("Ingrese el modelo del Camion: ");
                    int anioCamion = datos.pedirEntero("Ingrese la fecha del Camion: ");
                    double precioCamion= datos.pedirDecimal("Ingrese el precio del Camion: ");
                    int capacidadCamion = datos.pedirEntero("Ingrese la capacidad de carga: ");
                    int ejesCamion= datos.pedirEntero("Ingrese ejes del Camion: ");

                    System.out.println("----------------------------------------------------");
                    Camion camion = new Camion(marcaCamion, modeloCamion, anioCamion, precioCamion, capacidadCamion, ejesCamion);
                    camion.mostrarInfo();
                    camion.encender();
                    camion.cargarMercancia();
                    camion.mostrarCapacidad();
                    camion.aplicarDescuento();
                    break;
                case 3:
                    System.out.println("Total de vehiculos: "+Vehiculo.totalVehiculos);
                    
                    break;
                case 4:
                    System.out.println("-----------ADIOS----------");
                    break;
                default:System.out.println("Opcion invalida");

            }
        }while (opc != 4);
    }
}