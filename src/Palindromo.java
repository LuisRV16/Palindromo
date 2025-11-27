public class Palindromo {
    public static void main(String[] args) {
        // TODO code application logic here
        CPalindromo P = new CPalindromo();
        String s = "Anita lava la tina";
        P.SetS(s);
        P.Palindromo();
        if (P.getP()) {//si la propiedad booleana es true, entonces:
            System.out.println("El enunciado "+s+" es Palindromo");
        }else{//si la propiedad booleana es false, entonces:
            System.out.println("El enunciado "+s+" no es Palindromo");
        }
    }
    
}
