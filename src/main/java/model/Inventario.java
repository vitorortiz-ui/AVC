package model;

public class Inventario {

    public static Item arma;
    public static Item armadura;
    public static Item bota;
    public static Item capacete;

   public static void equipar(Item item) {
    System.out.println("Equipando: " + item.getNome() + " | Tipo: " + item.getTipo());
    switch (item.getTipo()) {
        case "ARMA" -> arma = item;
        case "ARMADURA" -> armadura = item;
        case "BOTA" -> bota = item;
        case "CAPACETE" -> capacete = item;
        default -> System.out.println("⚠️ Tipo não reconhecido: " + item.getTipo());
    }
    System.out.println("Arma: " + arma + " | Armadura: " + armadura + " | Bota: " + bota + " | Capacete: " + capacete);
}

    public static void limpar() {
        arma = null;
        armadura = null;
        bota = null;
        capacete = null;
    }

    public static int getBonusDano() {
        int total = 0;
        if (arma != null) total += arma.getDano();
        if (armadura != null) total += armadura.getDano();
        if (bota != null) total += bota.getDano();
        if (capacete != null) total += capacete.getDano();
        return total;
    }

    public static int getBonusVida() {
        int total = 0;
        if (arma != null) total += arma.getVida();
        if (armadura != null) total += armadura.getVida();
        if (bota != null) total += bota.getVida();
        if (capacete != null) total += capacete.getVida();
        return total;
    }

    public static int getBonusSorte() {
        int total = 0;
        if (arma != null) total += arma.getSorte();
        if (armadura != null) total += armadura.getSorte();
        if (bota != null) total += bota.getSorte();
        if (capacete != null) total += capacete.getSorte();
        return total;
    }
}