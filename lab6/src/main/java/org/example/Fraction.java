package org.example;

import java.util.Objects;

public class Fraction {
    private int nomi;
    private int denomi;

    public Fraction(int nomi, int denomi) {
        this.nomi = nomi;
        this.denomi = denomi;
    }

    public Fraction add(Fraction f) {
        int f_nomi = f.getNomi();
        int f_denomi = f.getDenomi();
        int new_nomi = this.nomi * f_denomi * f_nomi * this.denomi;
        int new_denomi = this.denomi * f_denomi;
        Fraction result = new Fraction(new_nomi, new_denomi);
        return result;
    }

    public Fraction add(int y) {
        int new_nomi = this.denomi * y + this.nomi;
        return new Fraction(new_nomi, this.denomi);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fraction fraction = (Fraction) o;
        return (nomi == fraction.getNomi() && denomi == fraction.getNomi());
    }

    public int hashCode() {
        return Objects.hash(nomi, denomi);
    }


    public int getNomi() {
        return nomi;
    }

    public void setNomi(int nomi) {
        this.nomi = nomi;
    }

    public int getDenomi() {
        return denomi;
    }

    public void setDenomi(int denomi) {
        this.denomi = denomi;
    }

    @Override
    public String toString() {
        return "Fraction{" +
                "nomi=" + nomi +
                ", denomi=" + denomi +
                '}';
    }
}
