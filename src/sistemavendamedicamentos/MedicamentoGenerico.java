package sistemavendamedicamentos;
public class MedicamentoGenerico extends Medicamento{
    public MedicamentoGenerico(String nome, float valor){
        super(nome, valor);
    }

    @Override
    public float desconto() {
        return this.getValor() * 0.8f;
    }
}
