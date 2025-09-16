package exerc01_geometria;

// TODO 17: precisamos importar a classe TrianguloRetangulo
import exerc01_geometria.dimensao.bidimensional.TrianguloRetangulo;

public class Exerc01_Geometria {
    public static void main(String[] args) {
        
        // TODO 12: criar objeto da classe TrianguloRetangulo
        TrianguloRetangulo t = new TrianguloRetangulo();

        // TODO 13: erro na criação do objeto (se não tivesse importado a classe)
        // Isso acontece porque a classe está em outro pacote.

        // TODO 14: para resolver, é necessário importar a classe.
        // Fizemos isso na linha "import exerc01_geometria.dimensao.bidimensional.TrianguloRetangulo;"

        // TODO 15: se mudarmos a classe TrianguloRetangulo para "public"
        // ela poderá ser acessada de outros pacotes.

        // TODO 16: mesmo sendo public, ainda precisa da importação para ser reconhecida.

        // TODO 18: atribuindo valores diretamente
        t.cateto1 = 3;
        t.cateto2 = 4;
        t.hipotenusa = 5;
        t.alturaHipotenusa = 2.4;

        // TODO 19: é possível fazer a atribuição porque usamos o modificador "default"
        // (sem private). Se fosse "private", não seria possível.

        // TODO 20: para resolver o erro caso fossem "private",
        // precisaríamos usar métodos getters e setters.

        System.out.println("Área: " + t.calcularArea());
        System.out.println("Perímetro: " + t.calcularPerimetro());
    }
}