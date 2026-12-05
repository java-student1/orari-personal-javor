import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrariJavor {
    private Map<String, List<String>> orari;

    public OrariJavor() {
        orari = new LinkedHashMap<>();
        orari.put("E Hënë", new ArrayList<>());
        orari.put("E Martë", new ArrayList<>());
        orari.put("E Mërkurë", new ArrayList<>());
        orari.put("E Enjte", new ArrayList<>());
        orari.put("E Premte", new ArrayList<>());
        orari.put("E Shtunë", new ArrayList<>());
        orari.put("E Diel", new ArrayList<>());
    }

    public void shtoAktivitet(String dita, String koha, String aktiviteti) {
        if (orari.containsKey(dita)) {
            orari.get(dita).add(koha + " -> " + aktiviteti);
        } else {
            System.out.println("Gabim: Dita '" + dita + "' nuk është shkruar saktë.");
        }
    }

    public void shfaqOrarin() {
        System.out.println("=================================");
        System.out.println("       ORARI PERSONAL JAVOR      ");
        System.out.println("=================================");

        for (Map.Entry<String, List<String>> dita : orari.entrySet()) {
            System.out.println("\n" + dita.getKey() + ":");
            List<String> aktivitetet = dita.getValue();

            if (aktivitetet.isEmpty()) {
                System.out.println("  (Ditë e lirë - pa aktivitete)");
            } else {
                for (String akt : aktivitetet) {
                    System.out.println("  - " + akt);
                }
            }
        }
    }
}
