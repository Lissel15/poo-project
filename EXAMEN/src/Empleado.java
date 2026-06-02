abstract public class Empleado{
    //ATRIBUTOS
    String nombre;
    String apellidoPaterno;
    float numeroSS;
    String tipoEmpleado;

    //DESARROLLO DE CONSTRUCTOR
    public Empleado(String nombre, String apellidoPaterno, float numeroSS, String tipoEmpleado){
        this.nombre=nombre;
        this.apellidoPaterno=apellidoPaterno;
        this.numeroSS=numeroSS;
        this.tipoEmpleado=tipoEmpleado;
    }

    public abstract void Ingreso();
    public void mostrarEmpleado(){
        System.out.println("***EMPLEADO***"+"\n"
                            +"NOMBRE: "+nombre+" "+apellidoPaterno+"\n"+
                            "NUMERO DE SEGURO SOCIAL"+ numeroSS+"\n"+
                            "TIPO DE EMPLEADO: "+ tipoEmpleado);
    }
}

class EmpleadoAsalariado extends Empleado{
    float salarioSemanal;

    //DESARROLLO DE CONSTRUCTOT
    public EmpleadoAsalariado(String nombre, String apellidoPaterno, float numeroSS, String tipoEmpleado, float salarioSemanal){
        super(nombre, apellidoPaterno,numeroSS, tipoEmpleado);
        this.salarioSemanal=salarioSemanal;
    }
    public void mostrarEmpleado(){
        System.out.println("***EMPLEADO***"+"\n"
                            +"NOMBRE: "+nombre+" "+apellidoPaterno+"\n"+
                            "NUMERO DE SEGURO SOCIAL"+ numeroSS+"\n"+
                            "TIPO DE EMPLEADO: "+ tipoEmpleado);
    }
    @Override
    public void Ingreso(){
        salarioSemanal*=4;
        System.out.println("SU SALARIO SEMANAL ES: "+ salarioSemanal);
    }
    public void IngresoInvalido(){
        if (salarioSemanal==0){
            System.out.println("NO TIENE SALARIO");
        }
        
    }
}

class EmpleadoPorHoras extends Empleado{
    float sueldoPorHora;
    float horas;

    //CONSTRUCTOR
    public EmpleadoPorHoras(String nombre, String apellidoPaterno, float numeroSS, String tipoEmpleado, float sueldoPorHora, float horas){
        super(nombre, apellidoPaterno, numeroSS, tipoEmpleado);
        this.sueldoPorHora=sueldoPorHora;
        this.horas=horas;
    }
    public void mostrarEmpleado(){
        System.out.println("***EMPLEADO***"+"\n"
                            +"NOMBRE: "+nombre+" "+apellidoPaterno+"\n"+
                            "NUMERO DE SEGURO SOCIAL: "+ numeroSS+"\n"+
                            "TIPO DE EMPLEADO: "+ tipoEmpleado);
    }
    
    public void EstablecerHoras(){
        if (horas>168){
            System.out.println("VALOR INCORRECTO DE HORAS, DEBEN SER MENORES A 168");
        }else if(horas==0){
            System.out.println("VALOR INVÁLIDO, NO PUEDE TENER 0 HORAS");
        }
    }
    @Override
    public void Ingreso(){
        if(sueldoPorHora>0){
        sueldoPorHora*=horas;
        System.out.println("SU INGRESO ES DE: "+ sueldoPorHora);
        }
    }
    public void IngresoInvalido(){
        if (sueldoPorHora==0){
            System.out.println("NO TIENE SALARIO");
        }
        
    }






}

class EmpleadoComision extends Empleado{

    float ventasBrutas;
    float tarifaComision;

    //CONSTRUCTOR
    public EmpleadoComision(String nombre, String apellidoPaterno, float numeroSS, String tipoEmpleado, float ventasBrutas, float tarifaComision){
        super(nombre, apellidoPaterno, numeroSS, tipoEmpleado);
        this.ventasBrutas=ventasBrutas;
        this.tarifaComision=tarifaComision;
    }
    public void mostrarEmpleado(){
        System.out.println("***EMPLEADO***"+"\n"
                            +"NOMBRE: "+nombre+" "+apellidoPaterno+"\n"+
                            "NUMERO DE SEGURO SOCIAL"+ numeroSS+"\n"+
                            "TIPO DE EMPLEADO: "+ tipoEmpleado);
    }

    @Override
    public void Ingreso(){
        if (ventasBrutas>0){
            ventasBrutas*=tarifaComision;
            System.out.println("SU INGRESO ES DE: "+ ventasBrutas);
        }
    }
    
    public void ventasNulas(){
        if (ventasBrutas==0){
            System.out.println("NO TIENE VENTAS, INGRESAR NÚMERO DE VENTAS VPALIDO");
        }else{
            System.out.println("SUS VENTAS SON: "+ventasBrutas);
        }
    }
    

}

class EmpleadoBaseMasComision extends EmpleadoComision{
    float salarioBase;

    //DESARROLLO DE CONSTRUCTOR
    public EmpleadoBaseMasComision(String nombre, String apellidoPaterno, float numeroSS, String tipoEmpleado, float ventasBrutas, float tarifaComision, float salarioBase){
        super(nombre, apellidoPaterno, numeroSS, tipoEmpleado, ventasBrutas, tarifaComision);
        this.salarioBase=salarioBase;
    }
    public void mostrarEmpleado(){
        System.out.println("***EMPLEADO***"+"\n"
                            +"NOMBRE: "+nombre+" "+apellidoPaterno+"\n"+
                            "NUMERO DE SEGURO SOCIAL"+ numeroSS+"\n"+
                            "TIPO DE EMPLEADO: "+ tipoEmpleado);
    }
    @Override
    public void Ingreso(){
        salarioBase+=(ventasBrutas*tarifaComision);
        System.out.println("SU INGRESO ES DE: "+ salarioBase);
    }
}

class main{
    public static void main(String[] args) {
        //empleados asalariados
        EmpleadoAsalariado empleadoAsalariado1=new EmpleadoAsalariado("LISSEL", "POLVO", 132421, "ASALARIADO", 2500);
        empleadoAsalariado1.mostrarEmpleado();
        empleadoAsalariado1.Ingreso();
        empleadoAsalariado1.IngresoInvalido();

        EmpleadoAsalariado empleadoAsalariado2=new EmpleadoAsalariado("CONSTANZA", "SANCHEZ", 743509, "ASALARIADO", 4500);
        empleadoAsalariado2.mostrarEmpleado();
        empleadoAsalariado2.Ingreso();
        empleadoAsalariado2.IngresoInvalido();

        EmpleadoAsalariado empleadoAsalariado3=new EmpleadoAsalariado("CAMILA", "OCOTITLA", 7543094, "ASALARIADO", 3500);
        empleadoAsalariado3.mostrarEmpleado();
        empleadoAsalariado3.Ingreso();
        empleadoAsalariado3.IngresoInvalido();

        //emplados de base más comisión

        EmpleadoBaseMasComision empleadoBaseMasComision1=new EmpleadoBaseMasComision("BRIANA", "MENDEZ", 6774040, "EMPLADO DE BASE POR COMISIÓN", 15, 500, 3000);
        empleadoBaseMasComision1.mostrarEmpleado();
        empleadoBaseMasComision1.Ingreso();

        EmpleadoBaseMasComision empleadoBaseMasComision2=new EmpleadoBaseMasComision("CAMILA", "JUAREZ", 654983498, "EMPLADO DE BASE POR COMISIÓN", 30, 500, 1500);
        empleadoBaseMasComision2.mostrarEmpleado();
        empleadoBaseMasComision2.Ingreso();

        //empleados por horas

        EmpleadoPorHoras empleadoPorHoras1=new EmpleadoPorHoras("FERNANDA", "FLORES", 8529305, "EMPLEADO POR HORAS", 850, 3);
        empleadoPorHoras1.mostrarEmpleado();
        empleadoPorHoras1.EstablecerHoras();
        empleadoPorHoras1.Ingreso();
        empleadoPorHoras1.IngresoInvalido();
        
        EmpleadoPorHoras empleadoPorHoras2=new EmpleadoPorHoras("LISA", "VEGA", 5380496, "EMPLEADO POR HORAS", 750, 5);
        empleadoPorHoras2.mostrarEmpleado();
        empleadoPorHoras2.EstablecerHoras();
        empleadoPorHoras2.Ingreso();
        empleadoPorHoras2.IngresoInvalido();
    }


}