public class InvertBinaryTree {
    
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
}
