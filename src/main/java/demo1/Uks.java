package com.example.demo1;

public class Uks {
    private boolean onAuto;
    private boolean onAvatud;

    public Uks(boolean onAuto) {
        this.onAuto = onAuto;
        this.onAvatud = false;}

    public boolean kasOnAuto() { return onAuto; }
    public boolean kasOnAvatud() { return onAvatud; }

    public void ava() { this.onAvatud = true; }}