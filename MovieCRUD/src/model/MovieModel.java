package model;

public class MovieModel {
    private int    idFilm;
    private String judul;
    private float  alur;
    private float  penokohan;
    private float  akting;
    private float  nilai;

    public MovieModel() {}

    public MovieModel(int idFilm, String judul, float alur, float penokohan, float akting, float nilai) {
        this.idFilm    = idFilm;
        this.judul     = judul;
        this.alur      = alur;
        this.penokohan = penokohan;
        this.akting    = akting;
        this.nilai     = nilai;
    }

    public MovieModel(String judul, float alur, float penokohan, float akting) {
        this.judul     = judul;
        this.alur      = alur;
        this.penokohan = penokohan;
        this.akting    = akting;
        this.nilai     = (alur + penokohan + akting) / 3f;
    }

    public int    getIdFilm()    { return idFilm; }
    public String getJudul()     { return judul; }
    public float  getAlur()      { return alur; }
    public float  getPenokohan() { return penokohan; }
    public float  getAkting()    { return akting; }
    public float  getNilai()     { return nilai; }

    public void setIdFilm(int idFilm)       { this.idFilm    = idFilm; }
    public void setJudul(String judul)      { this.judul     = judul; }
    public void setAlur(float alur)         { this.alur      = alur; }
    public void setPenokohan(float p)       { this.penokohan = p; }
    public void setAkting(float akting)     { this.akting    = akting; }
    public void setNilai(float nilai)       { this.nilai     = nilai; }

    public void hitungNilai() {
        this.nilai = (this.alur + this.penokohan + this.akting) / 3f;
    }
}