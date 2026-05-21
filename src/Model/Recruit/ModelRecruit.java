package Model.Recruit;

public class ModelRecruit {
    private Integer id;
    private String nama;
    private String path;       // "Android Dev" atau "Web Dev"
    private int writing;
    private int coding;
    private int interview;
    private float score;
    private String status;     // "DITERIMA" atau "TIDAK DITERIMA"

    // getter setter

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getWriting() {
        return writing;
    }

    public void setWriting(int writing) {
        this.writing = writing;
    }

    public int getCoding() {
        return coding;
    }

    public void setCoding(int coding) {
        this.coding = coding;
    }

    public int getInterview() {
        return interview;
    }

    public void setInterview(int interview) {
        this.interview = interview;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Hitung nilai akhir
    public void hitungScoreDanStatus() {
        this.score = (writing + coding + interview) / 3.0f;
        this.status = (this.score >= 85) ? "DITERIMA" : "TIDAK DITERIMA";
    }
}
