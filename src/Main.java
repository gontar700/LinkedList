import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        IntNode node = null;
        IntNode anchor = null;
        int num;
        System.out.println("Insert num");
        num = reader.nextInt();
        node = new IntNode(num);
        anchor = node;
//        for (int i=0;i<5;i++){
//            System.out.println("Insert num");
//            num = reader.nextInt();
//            node = addItemLstAtTheBeginning(num,node);
//        }
        //System.out.println(anchor);

        for (int i=0;i<5;i++){
            System.out.println("Insert num");
            num = reader.nextInt();
            node = addItemLstAtTheEnd(num,node);
        }
        System.out.println(node);

    }
    /* this function receives num and pointer to the last IntNode
         The function adds num to the last place
     return the pointer of the last node  */
    public static IntNode addItemLstAtTheBeginning(int num, IntNode node){
        node.setNext(new IntNode(num));
        return node.getNext();
    }

    public static IntNode addItemLstAtTheEnd(int num, IntNode first){
        IntNode node = new IntNode(num);
        node.setNext(first);
        return node;
    }
}