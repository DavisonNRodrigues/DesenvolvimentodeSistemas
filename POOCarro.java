
package poocarro;


public class POOCarro {

  
    public static void main(String[] args) {
       Carro carro01 = new Carro();
       
       carro01.marca = "VW";
       carro01.modelo = "fusca";
       carro01.ano = 1964;
       carro01.Acelerar();
       carro01.exibirInfo();
       
       Carro carro02 = new Carro ();
       carro02.marca = "fiat";
       carro02.modelo = "Uno";
       carro02.ano = 1985;
       carro02.exibirInfo();
       
    }
    
}
