package com.example.demo1;

import java.util.Random;

public class Mangujuht {
    private com.example.demo1.Uks[] uksed;
    private Random juhus = new Random();

    public Mangujuht() {
        uksed = new com.example.demo1.Uks[3];
    }

    public void uueManguSeis() {
        int autoAsukoht = juhus.nextInt(3);
        for (int i = 0; i < 3; i++) {
            uksed[i] = new com.example.demo1.Uks(i == autoAsukoht);
        }
    }

    // Saatejuht avab ukse, kus on kits ja mida mängija ei valinud
    public int avaKits(int mangijaValik) {
        for (int i = 0; i < 3; i++) {
            if (i != mangijaValik && !uksed[i].kasOnAuto()) {
                uksed[i].ava();
                return i;
            }
        }
        return -1;
    }

    // Kui programm vahetab, siis see meetod leiab miukse ukse peaks avama.
    public int valiVahetatavUks(int algneValik) {
        for (int i = 0; i < 3; i++) {
            // Uks ei tohi olla algne valik ja ei tohi olla juba avatud kits
            if (i != algneValik && !uksed[i].kasOnAvatud()) {
                return i;
            }
        }
        return algneValik;
    }

    public boolean kontrolliVoitu(int lõplikValik) {
        return uksed[lõplikValik].kasOnAuto();
    }
}