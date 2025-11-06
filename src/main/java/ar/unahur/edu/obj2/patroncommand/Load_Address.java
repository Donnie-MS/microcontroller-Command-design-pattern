package ar.unahur.edu.obj2.patroncommand;

public class Load_Address implements Operable{
    private Integer address;

    public Load_Address(Integer address) {
        this.address = address;
    }

    @Override
    public void execute(Programable micro) {
        micro.setAcumuladorA(micro.getAddr(address));
    }

}
