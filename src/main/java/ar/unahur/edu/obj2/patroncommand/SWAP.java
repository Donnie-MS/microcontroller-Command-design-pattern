package ar.unahur.edu.obj2.patroncommand;

public class SWAP implements Operable{

    @Override
    public void execute(Programable micro) {
        Integer auxVarA = micro.getAcumuladorA();
        Integer auxVarB = micro.getAcumuladorB();
        micro.setAcumuladorA(auxVarB);
        micro.setAcumuladorB(auxVarA);
    }

}
