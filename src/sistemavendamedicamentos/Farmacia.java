package sistemavendamedicamentos;

import java.util.ArrayList;
import java.util.List;

public class Farmacia {
    private List<Medicamento> carrinho = new ArrayList<>();
    
    
    public void addMedicamento(Medicamento m){
        carrinho.add(m);
    }
    
    public void fazerVenda(){
        float totalSemDesconto = 0;
        float totalComDesconto = 0;
        
        System.out.println("----------------Resumo da compra----------------");
        
        for (Medicamento m : carrinho) {
            System.out.println("- " + m);
           
            totalSemDesconto += m.getValor();
            totalComDesconto += m.desconto();
        }
        System.out.println("------------------------------------------------");
        System.out.printf("Total sem desconto: R$ %.2f\n", totalSemDesconto);
        System.out.printf("Total com desconto: R$ %.2f\n", totalComDesconto);
        
        
    }
}
