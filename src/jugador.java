public class jugador {
    
    private String nombre;
    private int nivel;
    private int puntuaje;

    public jugador(String nombre,int nivel,int puntuaje){

        this.nombre = nombre;
        this.nivel = nivel;
        this.puntuaje = puntuaje;
    }

    public String getnombre(){

        return nombre;
    }

    public int getnivel(){
        
        return nivel;
    }

    public int getpuntuaje(){

        return puntuaje;
    }




}
