package com.example.project;

public class haj {
    String nev;
    String besorolas;
    String hajkoronatipusa;
    int hajszalak;

    public haj(String nev, String besorolas, String hajkoronatipusa, int hajszalak) {
        this.nev = nev;
        this.besorolas = besorolas;
        this.hajkoronatipusa = hajkoronatipusa;
        this.hajszalak = hajszalak;
    }


    @Override
    public String toString() {
        return  String.format("%s , %s, Hajtípus: %s, %d db hajszál", this.nev, this.besorolas, this.hajkoronatipusa, this.hajszalak);
    }

}

