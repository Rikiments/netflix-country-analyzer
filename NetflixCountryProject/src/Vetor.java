/**
 *
 * @author Rafael Riki Nacimento de Oliveira
 */

import java.io.*;
public class Vetor {

    Pais[] A; // armazena os elementos do vetor
    int capacity; // capacidade do vetor - length
    int size; // elementos no vetor - qtde elementos 

    public Vetor(int capacity) {
        A = new Pais[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    public boolean isEmpty() {
        //verifica se o vetor esta vazio ou nao 
        if(size == 0 )
            return true;
        else
            return false;      
    }

    public boolean isFull(){
        //verifica se o vetor esta cheio
        if(size == capacity)
            return true;
        else
            return false;
    }

    public int size() {
        // retornar a qtde de elementos no vetor 
        return size;
    }

    public Pais get(int i) throws Exception {
        // retorna o elemento da posição i
        if(i<0 || i>=size)
            throw new Exception("Posição invalida"); 
        return A[i];
    }

    public void set(int i, Pais n) throws Exception {
        // substitui o conteudo da posicao i por n
        if(i<0 || i>=size)
            throw new Exception("Posição invalida");
        A[i]=n;
    }

    public void add(int i, Pais n) throws Exception {
        if (isFull()) {
            throw new Exception("A lista esta cheia!! Impossivel inserir");
        }
        if (i < 0 || i > size) {
            throw new Exception("Índice inválido");
        }

        // Deslocar elementos para a direita para abrir espaço
        for (int j = size; j > i; j--) {
            A[j] = A[j - 1];
        }

        A[i] = n;
        size++;
    }

    public void remove(int i) throws Exception {
        if (isEmpty()){
            throw new Exception("A lista esta vazia!! Impossivel remover");
        }
        if (i < 0 || i >= size-1) {
            throw new Exception("Índice inválido");
        }

        // Deslocar elementos para a esquerda para preencher o espaço removido
        for (int j = i; j <= size - 2; j++) {
            A[j] = A[j + 1];
        }

        size--;
    }

    public int search(Pais n) {
        // busca o valor n na lista - retornando a posição ou -1, se nao existir
        for (int i = 0; i<size; i++)
            if(A[i].equals(n))
                return i;
        return -1;
    }

    public void show() {
        // mostra todo o conteudo da lista
        for (int i = 0; i<size; i++)
            System.out.println(A[i]);
        System.out.println("\nFim da lista");
    }

    public void lerArq(String nomeArq) {
        // ler o arquivo e armazenar os dados na lista
        try {
            FileReader arq = new FileReader(nomeArq);
            BufferedReader lerArq = new BufferedReader(arq);
            String linha;

            while ((linha = lerArq.readLine()) != null) { // Lê cada linha do arquivo
                String[] dados = linha.split(";"); // Divide a linha pelos ";"

                if (dados.length == 8) { // Confirma que há 8 campos na linha
                    String sigla = dados[0];
                    String pais = dados[1];
                    int qtdeTitulos = Integer.parseInt(dados[2]);
                    int qtdeShows = Integer.parseInt(dados[3]);
                    int qtdeFilmes = Integer.parseInt(dados[4]);
                    double tarifaBasica = Double.parseDouble(dados[5]);
                    double tarifaStandard = Double.parseDouble(dados[6]);
                    double tarifaPremium = Double.parseDouble(dados[7]);

                    // Criar objeto Pais e adicionar ao vetor
                    if (size < capacity) {
                        A[size] = new Pais(sigla, pais, qtdeTitulos, qtdeShows, qtdeFilmes, tarifaBasica, tarifaStandard, tarifaPremium);
                        size++; // Incrementa a quantidade de elementos
                    } else {
                        System.out.println("Vetor cheio! Não é possível adicionar mais elementos.");
                        break;
                    }
                }
            }

            lerArq.close(); 
            arq.close();
            System.out.println("Arquivo '" + nomeArq + "' lido com sucesso! " + size + " países carregados.");

        } catch (FileNotFoundException e) {
            System.out.println("Erro: Arquivo '" + nomeArq + "' não encontrado.");
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter os dados numéricos: " + e.getMessage());
        }
    }

    public void OrdenarPais() {
        // metodo para ordenar os paises em ordem alfabetica usando Bubble Sort 
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                if (A[j].getPais().compareTo(A[j + 1].getPais()) > 0) {
                    Pais temp = A[j];
                    A[j] = A[j + 1];
                    A[j + 1] = temp;
                }
            }
        }
    }

    public void OrdenarTitulos() {
        // Método para ordenar os países em ordem decrescente de títulos usando Insertion Sort
        for (int i = 1; i < size; i++) {
            Pais chave = A[i]; 
            int j = i - 1;
            while (j >= 0 && A[j].getQtdeTitulos() < chave.getQtdeTitulos()) {
                A[j + 1] = A[j];
                j--;
            }

            A[j + 1] = chave; 
        }
    }

    public void ConsultarPais(String opcaoSigla) {
        // Método para consultar um país por sigla
        for (int i = 0; i < size; i++) {
            if (A[i].getSigla().equalsIgnoreCase(opcaoSigla)) { 
                //equlsignorecase para comparar as siglas e ignorando a diferação de maiusculas e minusculas
                // Se a sigla for encontrada, imprime as informações do país usando toString()
                System.out.println(A[i].toString());
                return;
            }
        }
        System.out.println("País não encontrado.");
    }

    public void Estatisticas(int opcaoEstati){
        // Método para exibir estatísticas
        if(opcaoEstati == 1){
            // Descobrir qual país tem mais títulos
            int maxTitulos = 0;
            String paisMaxTitulos = "";
            for (int i = 0; i < size; i++) {
                if (A[i].getQtdeTitulos() > maxTitulos) {
                    maxTitulos = A[i].getQtdeTitulos();
                    paisMaxTitulos = A[i].getPais();
                }
            }
            System.out.println("País com mais títulos: " + paisMaxTitulos + " (" + maxTitulos + " títulos)");
        }
        else if(opcaoEstati == 2){
            // Descobrir qual país tem a tarifa mais alta
            double maxTarifa = 0;
            String paisMaxTarifa = "";
            for (int i = 0; i < size; i++) {
                if (A[i].getTarifaPremium() > maxTarifa) {
                    maxTarifa = A[i].getTarifaPremium();
                    paisMaxTarifa = A[i].getPais();
                }
            }
            System.out.println("País com a tarifa mais alta: " + paisMaxTarifa + " (R$ " + maxTarifa + ")");
        }
        else{
            System.out.println("Opção inválida, tente novamente.");
        }
    }
        
        
   
}
