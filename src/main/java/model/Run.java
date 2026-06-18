package model;

public class Run {
    private int id;
    private int playerId;
    private int areaAtual;
    private int encontros;
    private int kills;
    private int moedas;
    private int tempoSegundos;
    private boolean bossDerrotado;
    private boolean morreu;
    private int pontuacao;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }
    public int getAreaAtual() { return areaAtual; }
    public void setAreaAtual(int areaAtual) { this.areaAtual = areaAtual; }
    public int getEncontros() { return encontros; }
    public void setEncontros(int encontros) { this.encontros = encontros; }
    public int getKills() { return kills; }
    public void setKills(int kills) { this.kills = kills; }
    public int getMoedas() { return moedas; }
    public void setMoedas(int moedas) { this.moedas = moedas; }
    public int getTempoSegundos() { return tempoSegundos; }
    public void setTempoSegundos(int tempoSegundos) { this.tempoSegundos = tempoSegundos; }
    public boolean isBossDerrotado() { return bossDerrotado; }
    public void setBossDerrotado(boolean bossDerrotado) { this.bossDerrotado = bossDerrotado; }
    public boolean isMorreu() { return morreu; }
    public void setMorreu(boolean morreu) { this.morreu = morreu; }
    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int pontuacao) { this.pontuacao = pontuacao; }
}