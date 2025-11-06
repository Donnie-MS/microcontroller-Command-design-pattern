package ar.unahur.edu.obj2.patroncommand;

public class LODV_val implements Operable{
    private Integer value;

    LODV_val(Integer value) {
        this.value  = value;
    }

    @Override
    public void execute(Programable micro) {
        micro.setAcumuladorA(this.value);
    }
    
    
}
