package desafiofluxo;

public class ParametrosInvalidosException extends Exception {

    public ParametrosInvalidosException(int parametroUm, int parametroDois) {
        super("O segundo parâmetro deve ser maior que o primeiro");
    }
}