public class App {
    public static void main(String[] args) throws Exception {
      Aluno alunoA = new Aluno() ;
      alunoA.nome = "Guilherme";
      alunoA.matricula = 4735743;
      alunoA.notaAv1 = 1.5;
      alunoA.notaAv2 = 7.7;
      
      alunoA.setNotaAv1(7);
      alunoA.setNotaAv2(7);

      Aluno alunoB = new Aluno() ;
      alunoB.nome = "Marcos";
      alunoB.matricula = 44236489;
      alunoB.notaAv1 = 5;
      alunoB.notaAv2 = 10;

      alunoA.imprimirDados();
      alunoA.getSituacao();
      alunoB.imprimirDados();
      alunoB.getSituacao();

    }
}