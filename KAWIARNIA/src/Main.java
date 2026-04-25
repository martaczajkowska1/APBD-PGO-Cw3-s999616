public static void main(String[] args){

    ProduktMenu produkt1 = new ProduktMenu("1", "Latte", 20.0, "Kawa");
    ProduktMenu produkt2 = new ProduktMenu("2", "MatchaLatte", 22.50, "Matcha");
    ProduktMenu produkt3 = new ProduktMenu("3", "Szarlotka", 18.00, "Ciasto");

    KlientKawiarni klient = new KlientKawiarni(50, "Jan", "Kowalski", "j.kowalski@mail.pl");

    Zamowienie zamowienie = new Zamowienie(klient);
    zamowienie.dodajProdukt(produkt1);
    zamowienie.dodajProdukt(produkt2);
    zamowienie.dodajProdukt(produkt3);

    System.out.println(klient);
    System.out.println(zamowienie);
    System.out.println("Łączna wartość: " + zamowienie.policzWartosc());
    System.out.println("Liczba pozycji: " + zamowienie.policzLiczbeProduktow());
    System.out.println("Liczba produktów utworzonych w systemie: " + ProduktMenu.getLiczbaProduktow());

    ProduktMenu kopiaLatte = new ProduktMenu("1", "Latte", 20.0, "Kawa");
    System.out.println("Czy produkty są równe (po ID)? " + produkt1.equals(kopiaLatte));

    zamowienie.oznaczJakoOplacone();
    System.out.println("Po opłaceniu: " + zamowienie);
}




