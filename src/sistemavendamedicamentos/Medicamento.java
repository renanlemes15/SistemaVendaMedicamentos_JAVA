package sistemavendamedicamentos;

import java.text.NumberFormat;
import java.util.Locale;

public abstract class Medicamento {
    private String nome;
    private float valor;
    
    public Medicamento(String nome, float valor) {
        this.nome = nome;
        this.valor = valor;
    }
    
    public abstract float desconto();
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }
    
    protected String formatarValor(double valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return nf.format(valor);
    }

    @Override
    public String toString() {
        return nome + " - R$: " + formatarValor(valor) + " -> R$ " + formatarValor(desconto());
    }
    
    
}
