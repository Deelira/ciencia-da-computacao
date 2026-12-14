public class ComputadorNormal extends Computador {


    public ComputadorNormal(BuilderNormal builder) {
        super(builder.builderPai);
    }


    public static class BuilderNormal {

        private final Computador.Builder builderPai = new Computador.Builder();

        public BuilderNormal armazenamento(String armazenamento) {
            builderPai.armazenamento(armazenamento);
            return this;
        }

        public BuilderNormal caixaDeSom(String caixaDeSom)    {
            builderPai.caixaDeSom(caixaDeSom);
            return this;
        }

        public BuilderNormal cooler(String cooler)        {
            builderPai.cooler(cooler);
            return this;
        }

        public BuilderNormal mouse(String mouse)         {
            builderPai.mouse(mouse);
            return this;
        }

        public BuilderNormal placaDeVideo(String placaDeVideo)  {
            builderPai.placaDeVideo(placaDeVideo);
            return this;
        }

        public BuilderNormal foneDeOuvido(String foneDeOuvido)  {
            builderPai.foneDeOuvido(foneDeOuvido);
            return this;
        }

        public BuilderNormal processador(String processador)   {
            builderPai.processador(processador);
            return this;
        }

        public BuilderNormal placaMae(String placaMae)      {
            builderPai.placaMae(placaMae);
            return this;
        }

        public BuilderNormal memoriaRam(String memoriaRam)    {
            builderPai.memoriaRam(memoriaRam);
            return this;
        }

        public BuilderNormal fonte(String fonte)         {
            builderPai.fonte(fonte);
            return this;
        }

        public BuilderNormal gabinete(String gabinete)      {
            builderPai.gabinete(gabinete);
            return this;
        }

        public BuilderNormal teclado(String teclado)       {
            builderPai.teclado(teclado);
            return this;
        }

        public BuilderNormal webcam(String webcam)        {
            builderPai.webcam(webcam);
            return this;
        }

        public ComputadorNormal build() {
            return new ComputadorNormal(this);
        }
    }
}