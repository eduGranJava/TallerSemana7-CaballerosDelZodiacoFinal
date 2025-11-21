import java.util.ArrayList;
import java.util.List;

public class Santuario {
    private List<Caballero> caballeros;

    public Santuario() {
        this.caballeros = new ArrayList<Caballero>();
    }

    public void registrar(Caballero c){
        caballeros.add(c);
    }

    public boolean modificar(int id, Caballero caballero){
        int inferior = 0;
        int superior = caballeros.size();
        int centro;
        while(inferior<=superior){
            centro = (inferior + superior)/2;
            if(id == caballeros.get(centro).getId()){
                caballeros.set(centro, caballero);
                return true;
            } else if (id < caballeros.get(centro).getId()) {
                superior = centro - 1;
            } else {
                inferior = centro + 1;
            }
        }
        return false;
    }

    public float calcularAporte(Caballero caballero){
        float aporte = caballero.getRecompensa()*0.10f;
        caballero.setAporteSantuario(aporte);
        return aporte;
    }

    public float calcularImpuesto(Caballero caballero){
        float impuesto;
        if(caballero.getRecompensaAnual()<=100000){
            impuesto = 0;
            caballero.setImpuesto(impuesto);
            return impuesto*100;
        } else if (caballero.getRecompensaAnual()>100000 && caballero.getRecompensaAnual()<=200000) {
            impuesto = 0.12f;
            caballero.setImpuesto(impuesto);
            return impuesto*100;
        } else if (caballero.getRecompensaAnual()>200000 && caballero.getRecompensaAnual()<=400000) {
            impuesto = 0.25f;
            caballero.setImpuesto(impuesto);
            return impuesto*100;
        } else {
            impuesto = 0.35f;
            caballero.setImpuesto(impuesto);
            return impuesto*100;
        }
    }
    
    public float calcularExceso (Caballero caballero){
        float exceso;
        if (caballero.getRecompensaAnual()<=100000){
            exceso = 0;
            caballero.setExceso(exceso);
            return exceso;
        } else if (caballero.getRecompensaAnual()>100000 && caballero.getRecompensaAnual()<=200000) {
            exceso = caballero.getRecompensaAnual() - 100000;
            caballero.setExceso(exceso);
            return exceso;
        } else if (caballero.getRecompensaAnual()>200000 && caballero.getRecompensaAnual()<=400000) {
            exceso = caballero.getRecompensaAnual() - 200000;
            caballero.setExceso(exceso);
            return exceso;
        } else {
            exceso = caballero.getRecompensaAnual() - 400000;
            caballero.setExceso(exceso);
            return exceso;
        }
    }

    public float calcularRecompensaNeta(Caballero caballero){
        float recompensaNeta = caballero.getRecompensa() - caballero.getAporteSantuario() - caballero.getExceso()*caballero.getImpuesto();
        caballero.setRecompensaNeta(recompensaNeta);
        return recompensaNeta;
    }

    public List<Caballero> obtenerCaballeros(){
        return caballeros;
    }
}
