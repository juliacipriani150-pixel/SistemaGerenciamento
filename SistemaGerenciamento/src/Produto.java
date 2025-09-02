public class Produto {

    private String cod;
    private String descri;
    private String uni;
    private int qtd;
    private float preco;
    public Produto(String cod, String descri) {
        this.cod = cod;
        this.descri = descri;
    }
    public String getCod() {
        return cod;
    }
    public void setCod(String cod) {
        this.cod = cod;
    }
    public String getDescri() {
        return descri;
    }
    public void setDescri(String descri) {
        this.descri = descri;
    }
    public String getUni() {
        return uni;
    }
    public void setUni(String uni) {
        this.uni = uni;
    }
    public int getQtd() {
        return qtd;
    }
    public void setQtd(int qtd) {
        this.qtd = qtd;
    }
    public float getPreco() {
        return preco;
    }
    public void setPreco(float preco) {
        this.preco = preco;
    }

    
}
