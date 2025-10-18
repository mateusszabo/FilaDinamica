public class FilaDinamica {
    private No primeiro;
    private No ultimo;

    public FilaDinamica() {
        primeiro = null;
        ultimo = null;
    }
    public void enfileirar(int dado){

        No novoNo = new No(dado);

        if (primeiro == null){
            primeiro = novoNo;
        } else{
            ultimo.proximo = novoNo;
        }
        ultimo = novoNo;
    }

    public void desinfileirar(){

        if (primeiro == null){
            System.out.println("A fila esta vazia");
        }else{
            primeiro = primeiro.proximo;

            if (primeiro == null){
                ultimo = null;
            }
        }

    }

    public void exibirFila(){

        No temp = primeiro;
        while (temp != null){
            System.out.print(temp.dado);
            System.out.print(" -> ");
            temp = temp.proximo;
        }

        System.out.println("null");
    }


}
