import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Main {
public static void main(String[] args) {
    
    Lista listaSimple = new Lista();
    listaSimple.AgregarAlFinal(5);
    listaSimple.AgregarAlFinal(10);
    listaSimple.AgregarAlInicio(3);
    listaSimple.listar();
    listaSimple.removerPosicion(1);
    listaSimple.listar();


}
   
}