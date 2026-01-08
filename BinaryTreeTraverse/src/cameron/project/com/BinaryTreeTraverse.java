package cameron.project.com;

public class BinaryTreeTraverse {
	
	public static void main(String[] args) {
		// create the binary tree
		BinaryTree bt = BinaryTree.create();
		  

		// traverse the binary tree using recursive InOrder traversal
		System.out.println("Nodes of binary tree on recursive InOrder traversal");
		  
		bt.inOrder();  
	}
}

class BinaryTree {
	static class TreeNode {
		int data;
		// complete binary tree definition
		TreeNode left;
		TreeNode right;
		

		TreeNode(int value) {
			this.data = value;
			left = right = null;
	    }
	}

	// root of binary tree
	TreeNode root;

	public void inOrder() {
		inOrder(root);
	}

	private void inOrder(TreeNode node) {
		// check if node is null 
		if (node == null) return;
		
		// print node during traversal
		inOrder(node.left);
		System.out.print(node.data + " ");
		inOrder(node.right);
	}

  /**
   * Java method to create binary tree with test data
   * 
   * @return a sample binary tree for testing
   */
public static BinaryTree create() {
	BinaryTree tree = new BinaryTree();
	TreeNode root = new TreeNode(7);
	// set tree.root to root
	tree.root = root;
	
	tree.root.left = new TreeNode(3);
	tree.root.left.left = new TreeNode(2);
	tree.root.left.left.left = new TreeNode(1);

	tree.root.left.right = new TreeNode(5);
	
	tree.root.right = new TreeNode(8);
	tree.root.right.right = new TreeNode(9);
	
	tree.root.left.right.left = new TreeNode(4);
	tree.root.left.right.right = new TreeNode(6);

	return tree;
  }

}