public class celula {
    private int estado;
    private boolean vivo;

    public celula(boolean vivo){
        this.vivo=vivo;
        this.estado=vivo?1:0;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public int getEstado() {
        return estado;
    }
}
