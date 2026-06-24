import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class App {

    static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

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

    public Node invertTree(Node root) {
        if (root == null) {
            return null;
        }

        Node leftInverted = invertTree(root.left);
        Node rightInverted = invertTree(root.right);

        root.left = rightInverted;
        root.right = leftInverted;

        return root;
    }

    public List<List<Node>> listLevels(Node root) {
        List<List<Node>> result = new ArrayList<>();
        
        if (root == null) {
            return result;
        }
        
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Node> currentLevel = new LinkedList<>();
            
            for (int i = 0; i < levelSize; i++) {
                Node currentNode = queue.poll();
                currentLevel.add(currentNode);
                
                if (currentNode.left != null) {
                    queue.add(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.add(currentNode.right);
                }
            }
            result.add(currentLevel);
        }
        
        return result;
    }

    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }
        
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) throws Exception {
        App bst = new App();
        
        int[] numeros = {4, 2, 7, 1, 3, 6, 9}; 

        Node root = bst.insert(numeros);
        
        System.out.println(" ÁRBOL ORIGINAL ");
        bst.printTree(root, 0);
        System.out.println("\n\n");
        
        System.out.println("LISTA POR NIVELES ");
        List<List<Node>> niveles = bst.listLevels(root);
        
        for (List<Node> nivel : niveles) {
            for (int i = 0; i < nivel.size(); i++) {
                System.out.print(nivel.get(i).value);
                if (i < nivel.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println(); 
        }
        System.out.println("\n\n");

        System.out.println(" PROFUNDIDAD MÁXIMA ");
        int profundidad = bst.maxDepth(root);
        System.out.println("Output: " + profundidad);
        System.out.println("\n\n");

        root = bst.invertTree(root);
        
        System.out.println(" ÁRBOL INVERTIDO ");
        bst.printTree(root, 0);
        System.out.println("\n\n");
    }
}