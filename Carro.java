
package poocarro;


public class Carro {
  String marca;
  String modelo;
  int ano;
  double velocidadeAtual =0;
  boolean  motorLigado = false;
  
  void Acelerar (){
      System.out.println("Estamos acelerando o carro!");      
  }
  void exibirInfo (){
      System.out.println("Marca:" +  marca + ", Modelo:" + modelo + ", Ano:" + ano);
  }
  
}
