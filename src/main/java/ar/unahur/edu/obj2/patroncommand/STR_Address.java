package ar.unahur.edu.obj2.patroncommand;

public class STR_Address implements Operable {
    private Integer address;

    public STR_Address(Integer address) {
        this.address = address;
    }

    @Override
    public void execute(Programable micro) {
        micro.setAddr(address);
    }
}
