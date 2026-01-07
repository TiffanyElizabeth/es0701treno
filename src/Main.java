public class Main {
    public static void main(String[] args) {
        try {
            Treno treno = new Treno("Freccia Rossa Express");

            // Aggiungi prima motrice
            System.out.println("Aggiunta Motrice 1...");
            treno.aggiungiVagone(new Motrice(1, 5000, 3000, 2500));

            // Aggiungi vagoni passeggeri
            System.out.println("Aggiunta Vagone Passeggeri 1...");
            treno.aggiungiVagone(new Passeggeri(2, 4000, 80));

            System.out.println("Aggiunta Vagone Passeggeri 2...");
            treno.aggiungiVagone(new Passeggeri(3, 4000, 75));

            // Aggiungi vagone cargo
            System.out.println("Aggiunta Vagone Cargo 1...");
            treno.aggiungiVagone(new Cargo(4, 3500, "Elettronica", 2000, true));

            // Aggiungi vagone ristorante (verrà posizionato a metà)
            System.out.println("Aggiunta Vagone Ristorante...");
            treno.aggiungiVagone(new Ristorante(5, 4500, 800, 1200));

            // Aggiungi altri vagoni
            System.out.println("Aggiunta Vagone Passeggeri 3...");
            treno.aggiungiVagone(new Passeggeri(6, 4000, 85));

            System.out.println("Aggiunta Vagone Cargo 2...");
            treno.aggiungiVagone(new Cargo(7, 3500, "Tessuti", 1500, false));

            // Aggiungi seconda motrice
            System.out.println("Aggiunta Motrice 2...");
            treno.aggiungiVagone(new Motrice(8, 5000, 3000, 2500));

            System.out.println("\n");

            // Stampa composizione finale
            treno.stampaCompTreno();

            // Test eccezioni
            System.out.println("\n--- TEST ECCEZIONI ---\n");

            try {
                System.out.println("Tentativo di aggiungere una terza motrice...");
                treno.aggiungiVagone(new Motrice(9, 5000, 3000, 2500));
            } catch (TroppeMotriciException e) {
                System.out.println("✓ Eccezione catturata: " + e.getMessage());
            }

            try {
                System.out.println("Tentativo di aggiungere un secondo ristorante...");
                treno.aggiungiVagone(new Ristorante(10, 4500, 800, 1200));
            } catch (TroppiRistorantiException e) {
                System.out.println("✓ Eccezione catturata: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Errore durante la composizione del treno: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
