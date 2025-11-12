package no.hvl.dat100.oppgave4;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

    public static boolean skriv(Blogg samling, String mappe, String filnavn) {
        boolean skrevet = false;

        try {

            String fullstifil = mappe + "/" + filnavn;

            PrintWriter writer = new PrintWriter(fullstifil);

            writer.print(samling.toString());

            writer.close();

            skrevet = true;
        }
        catch (FileNotFoundException e) {
            System.out.println("Feil ved skriving til fil: " + e.getMessage());
            skrevet = false;
        }

        return skrevet;
    }
}