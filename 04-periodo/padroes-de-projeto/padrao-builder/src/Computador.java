import java.util.Locale;

public class Computador {

    private String armazenamento;
    private String caixaDeSom;
    private String cooler;
    private String mouse;
    private String placaDeVideo;
    private String foneDeOuvido;
    private String processador;
    private String placaMae;
    private String memoriaRam;
    private String fonte;
    private String gabinete;
    private String teclado;
    private String webcam;

    public Computador (Builder builder){
        this.armazenamento = builder.armazenamento;
        this.caixaDeSom = builder.caixaDeSom;
        this.cooler = builder.cooler;
        this.mouse = builder.mouse;
        this.placaDeVideo = builder.placaDeVideo;
        this.foneDeOuvido = builder.foneDeOuvido;
        this.processador = builder.processador;
        this.placaMae = builder.placaMae;
        this.memoriaRam = builder.memoriaRam;
        this.fonte = builder.fonte;
        this.gabinete = builder.gabinete;
        this.teclado = builder.teclado;
        this.webcam = builder.webcam;
    }

    public String getArmazenamento() {
        return armazenamento;
    }

    public String getCaixaDeSom() {
        return caixaDeSom;
    }

    public String getCooler() {
        return cooler;
    }

    public String getMouse() {
        return mouse;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public String getFoneDeOuvido() {
        return foneDeOuvido;
    }

    public String getProcessador() {
        return processador;
    }

    public String getPlacaMae() {
        return placaMae;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public String getFonte() {
        return fonte;
    }

    public String getGabinete() {
        return gabinete;
    }

    public String getTeclado() {
        return teclado;
    }

    public String getWebcam() {
        return webcam;
    }

    public static class Builder {

        private String armazenamento;
        private String caixaDeSom;
        private String cooler;
        private String mouse;
        private String placaDeVideo;
        private String foneDeOuvido;
        private String processador;
        private String placaMae;
        private String memoriaRam;
        private String fonte;
        private String gabinete;
        private String teclado;
        private String webcam;

        public Builder armazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder caixaDeSom(String caixaDeSom) {
            this.caixaDeSom = caixaDeSom;
            return this;
        }

        public Builder cooler(String cooler) {
            this.cooler = cooler;
            return this;
        }

        public Builder mouse(String mouse) {
            this.mouse = mouse;
            return this;
        }

        public Builder placaDeVideo(String placaDeVideo) {
            this.placaDeVideo = placaDeVideo;
            return this;
        }

        public Builder foneDeOuvido(String foneDeOuvido) {
            this.foneDeOuvido = foneDeOuvido;
            return this;
        }

        public Builder processador(String processador) {
            this.processador = processador;
            return this;
        }

        public Builder placaMae(String placaMae) {
            this.placaMae = placaMae;
            return this;
        }

        public Builder memoriaRam(String memoriaRam) {
            this.memoriaRam = memoriaRam;
            return this;
        }

        public Builder fonte(String fonte) {
            this.fonte = fonte;
            return this;
        }

        public Builder gabinete(String gabinete) {
            this.gabinete = gabinete;
            return this;
        }

        public Builder teclado(String teclado) {
            this.teclado = teclado;
            return this;
        }

        public Builder webcam(String webcam) {
            this.webcam = webcam;
            return this;
        }

        public Computador build() {


            return new Computador(this);

        }


    }

    @Override
    public String toString() {
        return "Computador{" +
                "armazenamento='" + armazenamento + '\'' +
                ", caixaDeSom='" + caixaDeSom + '\'' +
                ", cooler='" + cooler + '\'' +
                ", mouse='" + mouse + '\'' +
                ", placaDeVideo='" + placaDeVideo + '\'' +
                ", foneDeOuvido='" + foneDeOuvido + '\'' +
                ", processador='" + processador + '\'' +
                ", placaMae='" + placaMae + '\'' +
                ", memoriaRam='" + memoriaRam + '\'' +
                ", fonte='" + fonte + '\'' +
                ", gabinete='" + gabinete + '\'' +
                ", teclado='" + teclado + '\'' +
                ", webcam='" + webcam + '\'' +
                '}';
    }
}
