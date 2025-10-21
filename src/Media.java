public class Media {

    static double nota_1 = 10.0;
    static double nota_2 = 6.5;
    static double nota_3  = 8.3;
    static double nota_4 = 6.5;

    public static void main(String[] args){
    double mediaCalculada = calcularMedia();
        imprimirMedia(mediaCalculada);
    }

    public static double calcularMedia(){
        double media = (nota_1 + nota_2 + nota_3 + nota_4)/4.0;
        return media;
    }

    public static void imprimirMedia(double media){
        System.out.println("======NOTAS======");
        System.out.println("NOTA 1 = "+ nota_1);
        System.out.println("NOTA 2 = " + nota_2);
        System.out.println("NOTA 3 = " + nota_3);
        System.out.println("NOTA 4 = " + nota_4);
        System.out.println("======MEDIA======");
        System.out.println("MEDIA: " + media);
        System.out.println("======FIM======");
    }
}
