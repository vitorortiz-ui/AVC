
package model;

public class Item {
    private String nome;
    private String tipo; // ARMA, ARMADURA, BOTA, CAPACETE
    private int dano;
    private int vida;
    private int sorte;
    private String raridade;

    public Item(String nome, String tipo, int dano, int vida, int sorte, String raridade) {
        this.nome = nome;
        this.tipo = tipo;
        this.dano = dano;
        this.vida = vida;
        this.sorte = sorte;
        this.raridade = raridade;
    }

    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public int getDano() { return dano; }
    public int getVida() { return vida; }
    public int getSorte() { return sorte; }
    public String getRaridade() { return raridade; }

    public String getStatsTexto() {
        StringBuilder sb = new StringBuilder();
        if (dano > 0)  sb.append("⚔️ +").append(dano).append(" Dano  ");
        if (vida > 0)  sb.append("❤️ +").append(vida).append(" Vida  ");
        if (sorte > 0) sb.append("🍀 +").append(sorte).append(" Sorte");
        if (sb.length() == 0) return "Sem atributos";
        return sb.toString().trim();
    }
}