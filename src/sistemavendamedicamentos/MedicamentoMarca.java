package sistemavendamedicamentos;

/**
 *
 * @author renan
 */
public class MedicamentoMarca extends Medicamento{
    private String marca;
    
    
    public MedicamentoMarca(String nome, float valor, String marca){
        super(nome, valor);
        this.setMarca(marca);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public float desconto() {
        return this.getValor() * 0.9f;
    }
    
    @Override
    public String toString() {
        return this.getNome() + " (" + this.getMarca() +  ") - R$: " + formatarValor(this.getValor()) + " -> R$ " + formatarValor(this.desconto());
    }
    
}
