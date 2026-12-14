public class ComputadorGamer extends Computador {

    // ===== Campos NOVOS (os 13 herdados ficam no pai) =====
    private boolean tecladoMecanico;
    private int mouseDpi;
    private boolean waterCooler;

    public ComputadorGamer(BuilderGamer builder) {
        // 1ª instrução obrigatória: entrega ao pai o builder DELE
        super(builder.builderPai);

        // Inicializa só os campos novos
        this.tecladoMecanico = builder.tecladoMecanico;
        this.mouseDpi = builder.mouseDpi;
        this.waterCooler = builder.waterCooler;
    }

    // ===== getters dos campos novos =====
    public boolean isTecladoMecanico() { return tecladoMecanico; }
    public int getMouseDpi()           { return mouseDpi; }
    public boolean isWaterCooler()     { return waterCooler; }

    // ===== toString sobrescrito: usa o do pai + extras =====
    @Override
    public String toString() {
        return "ComputadorGamer{" +
                "computador=" + super.toString() +
                ", tecladoMecanico=" + tecladoMecanico +
                ", mouseDpi=" + mouseDpi +
                ", waterCooler=" + waterCooler +
                '}';
    }

    // ===== BuilderGamer (mesmo padrão: composição do Builder do pai) =====
    public static class BuilderGamer {

        private final Computador.Builder builderPai = new Computador.Builder();

        // cópia dos campos novos
        private boolean tecladoMecanico;
        private int mouseDpi;
        private boolean waterCooler;

        // --- métodos encadeáveis dos campos NOVOS ---
        public BuilderGamer tecladoMecanico(boolean tecladoMecanico) {
            this.tecladoMecanico = tecladoMecanico;
            return this;
        }

        public BuilderGamer mouseDpi(int mouseDpi) {
            this.mouseDpi = mouseDpi;
            return this;
        }

        public BuilderGamer waterCooler(boolean waterCooler) {
            this.waterCooler = waterCooler;
            return this;
        }

        // --- repassadores dos 13 campos HERDADOS ---
        public BuilderGamer armazenamento(String armazenamento) {
            builderPai.armazenamento(armazenamento);
            return this;
        }

        public BuilderGamer caixaDeSom(String caixaDeSom) {
            builderPai.caixaDeSom(caixaDeSom);
            return this;
        }

        public BuilderGamer cooler(String cooler) {
            builderPai.cooler(cooler);
            return this;
        }

        public BuilderGamer mouse(String mouse) {
            builderPai.mouse(mouse);
            return this;
        }

        public BuilderGamer placaDeVideo(String placaDeVideo) {
            builderPai.placaDeVideo(placaDeVideo);
            return this;
        }

        public BuilderGamer foneDeOuvido(String foneDeOuvido) {
            builderPai.foneDeOuvido(foneDeOuvido);
            return this;
        }

        public BuilderGamer processador(String processador) {
            builderPai.processador(processador);
            return this;
        }

        public BuilderGamer placaMae(String placaMae) {
            builderPai.placaMae(placaMae);
            return this;
        }

        public BuilderGamer memoriaRam(String memoriaRam) {
            builderPai.memoriaRam(memoriaRam);
            return this;
        }

        public BuilderGamer fonte(String fonte) {
            builderPai.fonte(fonte);
            return this;
        }

        public BuilderGamer gabinete(String gabinete) {
            builderPai.gabinete(gabinete);
            return this;
        }

        public BuilderGamer teclado(String teclado) {
            builderPai.teclado(teclado);
            return this;
        }

        public BuilderGamer webcam(String webcam) {
            builderPai.webcam(webcam);
            return this;
        }

        public ComputadorGamer build() {
            return new ComputadorGamer(this);
        }
    }
}