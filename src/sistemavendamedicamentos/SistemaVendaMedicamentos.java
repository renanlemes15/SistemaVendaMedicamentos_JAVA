package sistemavendamedicamentos;
public class SistemaVendaMedicamentos {
    public static void main(String[] args) {
        Farmacia farmacia = new Farmacia();
        
        MedicamentoGenerico mg1 = new MedicamentoGenerico("Paracetamol", 10.00f);
        MedicamentoGenerico mg2 = new MedicamentoGenerico("Ibuprofeno", 15.00f);
        MedicamentoGenerico mg3 = new MedicamentoGenerico("Dipirona", 8.00f);
        
        MedicamentoMarca mm1 = new MedicamentoMarca("Aspirina", 20.00f, "Bayer");
        MedicamentoMarca mm2 = new MedicamentoMarca("Allegra", 35.00f, "Sanofi");
        
        farmacia.addMedicamento(mg1);
        farmacia.addMedicamento(mg2);
        farmacia.addMedicamento(mg3);
        
        farmacia.addMedicamento(mm1);
        farmacia.addMedicamento(mm2);
        
        farmacia.fazerVenda();
    }
    
}
