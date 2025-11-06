package ar.unahur.edu.obj2.patroncommand;

import java.lang.foreign.AddressLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MicroController implements Programable{
    private Integer acumuladorA = 0;
    private Integer acumuladorB = 0;
    private Integer pc = 0;
    private final List<Integer> memoria = new ArrayList<>(Collections.nCopies(MEM_SIZE, 0));
    private static final Integer MEM_SIZE = 1024;
    public MicroController() {
        this.reset();
    }

    @Override
    public void run(List<Operable> operaciones) {
        while (this.pc < operaciones.size()) {
            Operable op = operaciones.get(pc);
            try {
                op.execute(this);
                this.incProgramCounter();
            }
            catch (RuntimeException e){
                break;
            }
        }
    }

    @Override
    public void incProgramCounter() {
       this.pc++;
    }

    @Override
    public Integer getProgramCounter() {
        return this.pc;
    }

    @Override
    public void setAcumuladorA(Integer value) {
        this.acumuladorA = value;    
    }

    @Override
    public Integer getAcumuladorA() {
        return this.acumuladorA;
    }

    @Override
    public void setAcumuladorB(Integer value) {
        this.acumuladorB = value;
    }

    @Override
    public Integer getAcumuladorB() {
        return this.acumuladorB;
    }

    @Override
    public void setAddr(Integer addr) {
        this.checkAddress(addr);
        memoria.set(addr, (this.acumuladorA == null) ? 0 : this.acumuladorA);
    }

    @Override
    public Integer getAddr(Integer addr) {
        this.checkAddress(addr);
        return memoria.get(addr);
    }

    @Override
    public void reset() {
        this.pc = 0;
        this.acumuladorA = 0;
        this.acumuladorB = 0;
    }
    
    public void checkAddress(Integer address) {
        if (address >= MEM_SIZE || address < 0 || address == null) {
            throw new IllegalArgumentException("La addrees no existe en la memoria o no es valida" + address);
        }

    }
}