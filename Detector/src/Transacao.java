public class Transacao {
    private String id;
    private Double valor;
    private String status;
    private String CpfCliente;
    public Transacao(String id, Double valor, String status, String cpfCliente) {
        this.id = id;
        this.valor = valor;
        this.status = "PROCESSANDO";
        this.CpfCliente = cpfCliente;
    }
// ... getters e setters
    public String getId() {
        return  id;
    }

    public Double getValor(){
        return valor;
    }

    public String getStatus(){
    return status;
    }

    public String getCpfCliente() {
        return CpfCliente;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCpfCliente(String CpfCliente) {
        this.CpfCliente = CpfCliente;
    }
}