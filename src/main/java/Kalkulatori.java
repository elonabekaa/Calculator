import java.util.Scanner;

public class Kalkulatori {
    private Scanner scanner;

    public Kalkulatori() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== KALKULATORI AVANCUAR NE RRESHT ===");
        System.out.println("Shkruani shprehjen matematikore (p.sh: 80 + 50 ose 10 + 20 * 3):");
        System.out.print("Shprehja: ");
        String input = this.scanner.nextLine();

        try {
            double rezultati = this.llogaritShprehjen(input);
            if (!Double.isNaN(rezultati)) {
                System.out.println("---------------------------------------------");
                System.out.println("REZULTATI: " + rezultati);
                System.out.println("---------------------------------------------");
            }
        } catch (Exception var4) {
            System.out.println("GABIM: Shprehja nuk eshte valide! Sigurohuni qe keni lene hapesira midis numrave dhe operatoreve.");
        }

    }

    private double llogaritShprehjen(String shprehja) {
        String[] pjeset = shprehja.trim().split("\\s+");
        if (pjeset.length != 0 && !shprehja.isEmpty()) {
            double[] numrat = new double[pjeset.length];
            char[] operatoret = new char[pjeset.length];
            int numriCount = 0;
            int operatoriCount = 0;

            for(String pjesa : pjeset) {
                if (!pjesa.equals("+") && !pjesa.equals("-") && !pjesa.equals("*") && !pjesa.equals("/")) {
                    numrat[numriCount++] = Double.parseDouble(pjesa);
                } else {
                    operatoret[operatoriCount++] = pjesa.charAt(0);
                }
            }

            for(int i = 0; i < operatoriCount; ++i) {
                if (operatoret[i] == '*' || operatoret[i] == '/') {
                    double rezPjese = (double)0.0F;
                    if (operatoret[i] == '*') {
                        rezPjese = numrat[i] * numrat[i + 1];
                    } else {
                        if (numrat[i + 1] == (double)0.0F) {
                            System.out.println("GABIM: Pjesetimi me zero nuk lejohet!");
                            return Double.NaN;
                        }

                        rezPjese = numrat[i] / numrat[i + 1];
                    }

                    numrat[i] = rezPjese;

                    for(int j = i + 1; j < numriCount - 1; ++j) {
                        numrat[j] = numrat[j + 1];
                    }

                    --numriCount;

                    for(int j = i; j < operatoriCount - 1; ++j) {
                        operatoret[j] = operatoret[j + 1];
                    }

                    --operatoriCount;
                    --i;
                }
            }

            double rezultatiFinal = numrat[0];

            for(int i = 0; i < operatoriCount; ++i) {
                if (operatoret[i] == '+') {
                    rezultatiFinal += numrat[i + 1];
                } else if (operatoret[i] == '-') {
                    rezultatiFinal -= numrat[i + 1];
                }
            }

            return rezultatiFinal;
        } else {
            return (double)0.0F;
        }
    }
}
