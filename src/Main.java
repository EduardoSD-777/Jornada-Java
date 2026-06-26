import org.ietf.jgss.Oid;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    int [] colecaoint = {1,5,9,10,14,55,12,63,74,85};

    ArrayList<Integer> pares = new ArrayList<>();
    ArrayList<Integer> impares = new ArrayList<>();

    for(int i= 0; i < colecaoint.length; i++ ) {
        if (colecaoint[i] % 2 == 0) {
            pares.add(colecaoint[i]);
        }else {impares.add(colecaoint[i]);}
    }

    //Exibindo de forma crescente
    Collections.sort(pares);

   //Exibindo Decrecente
    Collections.sort(impares, Collections.reverseOrder());

    IO.println("Pares crescente ");
    for (int a : pares){

        IO.println(a);
    }

    IO.println("impares decrescente");
    for (int b : impares){

        IO.println( b);
    }
}
