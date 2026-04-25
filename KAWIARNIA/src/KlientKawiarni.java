public class KlientKawiarni {

    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String email;

    public KlientKawiarni(int idKlienta, String imie, String nazwisko, String email) {
        this.idKlienta = idKlienta;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
    }

    public String getPelneDane() {
        return toString();
    }

    @Override
    public String toString() {
       return "Klient [ID: " + idKlienta + "]: " + imie + " " + nazwisko + " (" + email + ")";
    }

    @Override

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        KlientKawiarni other = (KlientKawiarni) obj;
        return java.util.Objects.equals(idKlienta, other.idKlienta);
    }

    @Override
    public int hashCode() {

        return java.util.Objects.hash(idKlienta);
}
}

