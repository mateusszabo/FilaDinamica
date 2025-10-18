public class Main {
    public static void main(String[] args) {

        FilaDinamica fila1 = new FilaDinamica();

        fila1.enfileirar(2);
        fila1.enfileirar(5);
        fila1.enfileirar(7);


        fila1.exibirFila();

        fila1.desinfileirar();

        fila1.exibirFila();


    }
}