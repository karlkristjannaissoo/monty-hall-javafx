package com.example.demo1;

public class Statistika {
    private int mängeVahetades;
    private int võiteVahetades;
    private int mängePaigaleJäädes;
    private int võitePaigaleJäädes;

    public void lisaTulemus(boolean võitis, boolean vahetas) {
        if (vahetas) {
            mängeVahetades++;
            if (võitis) võiteVahetades++;} 
        else {
            mängePaigaleJäädes++;
            if (võitis) võitePaigaleJäädes++;}
    }

    public double arvutaProtsent(boolean vahetas) {
        int katsed = vahetas ? mängeVahetades : mängePaigaleJäädes;
        int võidud = vahetas ? võiteVahetades : võitePaigaleJäädes;
        if (katsed == 0) return 0;
        return (double) võidud / katsed * 100;}
    public double arvutaVõitudeOsakaal(boolean vahetas) {
        int võiteKokku = võiteVahetades + võitePaigaleJäädes;
        if (võiteKokku == 0) return 0;

        int huviPakkuvadVõidud = vahetas ? võiteVahetades : võitePaigaleJäädes;
        return (double) huviPakkuvadVõidud / võiteKokku * 100;}

    public String naitaStatistika() {
        int võiteKokku = võiteVahetades + võitePaigaleJäädes;

        return " Paigale jäämise vs vahetamise edukus:\n" +
                "Vahetades võideti: " + String.format("%.2f", arvutaProtsent(true)) + "% kordadest\n" +
                "Paigale jäädes võideti: " + String.format("%.2f", arvutaProtsent(false)) + "% kordadest\n\n" +

                " Võitude jaotus:\n" +
                "Kõikidest võitudest (" + võiteKokku + ") saadi:\n" +
                "- Vahetades: " + String.format("%.2f", arvutaVõitudeOsakaal(true)) + "%\n" +
                "- Paigale jäädes: " + String.format("%.2f", arvutaVõitudeOsakaal(false));}
}