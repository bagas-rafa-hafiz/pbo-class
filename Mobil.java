public class Mobil {
    String merk;
    int kecepatan;
    boolean mesinnyala;
    
    public Mobil (String merk) {
        this.merk = merk;
        this.kecepatan = 0;
        this.mesinnyala = false;


    }
    public void Nyalakan() {
        this.mesinnyala  = false;
        this.kecepatan = 0;
        System.out.println(merk +" : Mesin Berhasil Menyala,Kecepatan:" +kecepatan + "km/jam");


    }
   public void gas(){
    if(mesinnyala){
        this.kecepatan +=45;
        System.out.println(merk + ":gas berhasil ditekan,kecepatan :" +kecepatan+"km/jam");
    }else{
        System.out.println(merk + ":gas gagal di tekan,kecepatan:"+kecepatan+ "km/jam");

    }
   }
    


public void rem() {
    if(mesinnyala) {
        if (this.kecepatan >=40){
            this.kecepatan -=40;
            System.out.println(merk +" :rem berhasil di tekan,kecepatan:" +kecepatan+ "km/jam");
        }else{
            this.kecepatan =0;
            System.out.println(merk + "rem gagal ditekan,kecepatan : "+kecepatan+"km/jam");
        }
        }
    }
}