public class InsertBSTTest {

    public Node insert(int[] numeros) {
        Node root = null;

        for (int num : numeros) {
            root = insertNode(root, num);
        }

        return root;
    }

    
    private Node insertNode(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.value) {
            root.left = insertNode(root.left, value);
        } else {
            root.right = insertNode(root.right, value);
        }

        return root;
    }

    
    public void printTree(Node root, int space) {
        if (root == null) return;

        space += 5;

        printTree(root.right, space);

        System.out.println();
        for (int i = 5; i < space; i++) {
            System.out.print(" ");
        }
        System.out.println(root.value);

        printTree(root.left, space);
    }
}
