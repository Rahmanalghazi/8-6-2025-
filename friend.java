//Driver Class --> Tidak Butuk Menthod
public class friend {
    //property class
    String nama;
    int usia;
    String cita;
    String hobi;

    //Constructor
    public friend(String n, int u, String c, String h){
        nama = n;
        usia = u;
        cita = c;
        hobi = h;
    }

    //method untuk menampilkan data
    public void print() {
        System.out.println(nama);
        System.out.println("Usia : "+usia);
        System.out.println(cita);
        System.out.println(hobi);
    }
}
