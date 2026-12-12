package juego;

public class Cazador {
    private final String nombre;
    private int vida;
    private int pociones;
    private int energiaEspecial;

    public Cazador(String nombre) {
        this.nombre = nombre;
        this.vida = 150;
        this.pociones = 8;
        this.energiaEspecial = 0;
    }

    public String obtenerNombre() { return nombre; }
    public int obtenerVida() { return vida; }
    public int obtenerPociones() { return pociones; }
    public int obtenerEnergiaEspecial() { return energiaEspecial; }
    public boolean estaVivo() { return vida > 0; }

    public int atacar() {
        energiaEspecial = Math.min(100, energiaEspecial + 25);
        return 25;
    }

    public int ataqueEspecial() {
        if (energiaEspecial < 100) {
            return 0;
        }
        energiaEspecial = 0;
        return 50;
    }

    public boolean usarPocion() {
        if (pociones <= 0 || vida >= 150) {
            return false;
        }
        pociones--;
        vida = Math.min(150, vida + 50);
        return true;
    }

    public void recibirDanio(int dano) {
        vida = Math.max(0, vida - dano);
    }
}
