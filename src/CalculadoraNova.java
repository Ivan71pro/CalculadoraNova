public class CalculadoraNova {
    //Esse é o método com VarArgs (double...notas)
    public static double calculadoraMedia(double...notas) {
        //Se ninguém passar nenhuma nota, a média é 0
        if (notas.length == 0){
            return 0.0;
        }

        double soma = 0.0;

        //O Laço for-each passa por cada nota dentro do VarArgs
        for (double nota : notas){
            soma += nota; //Vai somando nota por nota
        }
        //Divide a soma total pela quantidade de notas passadas (notas.length)
        return soma / notas.length;

    }

    public static void main(String[] args) {
        //1. Mostra a média de Português (passa 3 notas)
        System.out.println("Média de português " + calculadoraMedia(8.5, 7.0, 9.0));

        //2. Mostra a média de Matemática (passa 4 notas)
        System.out.println("Média de Matemática " + calculadoraMedia(5.5, 6.0, 4.0, 7.5));
     }
}
