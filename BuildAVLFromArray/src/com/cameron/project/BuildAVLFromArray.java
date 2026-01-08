package com.cameron.project;

//========================================================
//Assignment: Build an AVL Tree from a Sorted Array
//Convention: balance = height(right) - height(left)
//Meaning: Negative = left-heavy, Positive = right-heavy
//========================================================

class Node {
	int key, height;
    Node left, right;

    Node(int key) {
        this.key = key;
        this.height = 1;
    }
}

public class BuildAVLFromArray {
	// -------------------------------------------------
    // Helper: Return height of a node
    // -------------------------------------------------
    int height(Node n) {
        // TODO: return 0 if n is null, otherwise n.height
    	if (n == null) {
    		return 0;
    	}
        return n.height;
    }
    
    // -------------------------------------------------
    // Helper: Compute balance factor (right - left)
    // -------------------------------------------------
    int getBalance(Node n) {
        // TODO: return height(n.right) - height(n.left)
        return height(n.right) - height(n.left);
    }
    // -------------------------------------------------
    // Recursively build AVL tree from sorted array
    // -------------------------------------------------
    Node buildAVLFromSortedArray(int[] arr, int start, int end) {
        // TODO:
        // 1. Base case: if start > end, return null
        // 2. Pick middle index as root
        // 3. Recursively build left and right subtrees
        // 4. Update height
        // 5. Return the root
    	if (start > end) {
    		return null;
    	}
    	
    	int mid = start + (end - start) / 2;
    	Node root = new Node(arr[mid]);
    	
    	root.left = buildAVLFromSortedArray(arr, start, mid - 1);
    	root.right = buildAVLFromSortedArray(arr, mid + 1, end);
    	
    	root.height = 1 + Math.max(height(root.left), height(root.right));
    	
        return root; 
    }

    // -------------------------------------------------
    // Inorder Traversal (Left → Root → Right)
    // -------------------------------------------------
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }
    // -------------------------------------------------
    // Preorder Traversal (Root → Left → Right)
    // -------------------------------------------------
    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }
    
 // -------------------------------------------------
    // Main for Testing
    // -------------------------------------------------
    public static void main(String[] args) {
        BuildAVLFromArray tree = new BuildAVLFromArray();

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        Node root = tree.buildAVLFromSortedArray(arr, 0, arr.length - 1);

        System.out.println("Inorder traversal:");
        tree.inorder(root);
        System.out.println();

        System.out.println("Preorder traversal:");
        tree.preorder(root);
        System.out.println();

        System.out.println("Root balance factor = " + tree.getBalance(root));
    }

}





