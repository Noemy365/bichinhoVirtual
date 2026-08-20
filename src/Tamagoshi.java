public class Tamagoshi {

    private String humor;
    private String nome;
    private int energia;
    private int fome;

    public Tamagoshi(String nome) {
        this.nome = "km";
        energia = 50;
        fome = 50;
        humor = "Normal";
    }

    public String getHumor() {
        if (energia >= 50 && fome >= 75) {
            return humor = "Normal";

        }else if (energia >=75 && fome >= 75){
            return humor = "Bravo";
        }else{return humor = "Ta mec";}

    }

    public String setHumor(String humor) {

        if (energia >= 50 && fome <= 50){
            humor = "Normal";
        } else if (energia >= 75 && fome >= 75){
            return humor = "Bravo";
        }else{
            return humor = "Ta mac";
        }
        return humor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia){;
        if (energia < 0 || energia > 100){
            IO.readln("Digite um valor valido: ");

        }else {
            this.energia = energia;
        }

    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        if (fome >= 0 && fome <= 100){
        this.fome = fome;
    }else {
        IO.println("Digite um valor valido: ");
    }

}

}


