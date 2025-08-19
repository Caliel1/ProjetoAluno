public class Aluno {
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;


    public String getNome(){
        return nome;
    }

    public int getMatricula(){
        return matricula;
    }

    public double getNotaAv1(){
        return notaAv1;
    }

    public double getNotaAv2(){
        return notaAv2;
    }

    public void setNotaAv1(double notaAv1 ){
        this.notaAv1 = notaAv1;
    }

     public void setNotaAv2(double notaAv2 ){
        this.notaAv2 = notaAv2;
    }

     public double calcularMedia(){
        return (notaAv1 + notaAv2)/2;
    }

    public void imprimirDados(){
        double media = calcularMedia();
        System.out.println("Nome: "+ nome);
        System.out.println("Matricula: "+ matricula);
        System.out.println("Nota da Av1: "+ notaAv1);
        System.out.println("Nota da av2: "+ notaAv2 );
        System.out.println("Média: "+ media);
        System.out.println("");
    }
 public void getSituacao(){
    double media = calcularMedia();
        if (media >= 7){
            System.out.println("Aprovado");
        }else if (media>= 5 && media< 7 ){
            System.out.println("Recuperação");
        }else{
            System.out.println("Reprovado");
        }
    }

}
