package aplicacion;

public class Hora {
    private int hora;
    private int minuto;


    public Hora (int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    // FASE VERDE de TDD (2º paso) y REFACTORIZACION (3º paso)

    public Hora siguienteMinuto(){
        if (minuto == 59) {
            if (hora == 23) {
                return new Hora (0, 0);
            }
            return new Hora (this.hora + 1, 0);
        }
        return new Hora (this.hora, this.minuto + 1);
    }
}