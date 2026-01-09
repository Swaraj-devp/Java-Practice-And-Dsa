package com.nt.CollectionFramework;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree01Traversal {

	// Represents a single node in the binary tree
	static class Node {
		int data; // The value of the node
		Node left; // Reference to the left child
		Node right; // Reference to the right child

		public Node(int data) {
			this.data = data;
			this.left = null;
			this.right = null; // Initially, left and right children are null
		}
	}

	// BinaryTree class contains methods for building and processing the tree
	static class BinaryTree {
		static int idx = -1; // To track the index while building the tree

		// Builds the binary tree from a preorder array representation
		public static Node buildTree(int nodes[]) {
			idx++; // Move to the next element in the array
			if (nodes[idx] == -1) {
				return null; // Return null for -1 (no node)
			}

			Node newNode = new Node(nodes[idx]); // Create a new node with the current data
			newNode.left = buildTree(nodes); // Recursively build the left subtree
			newNode.right = buildTree(nodes); // Recursively build the right subtree
			return newNode; // Return the created node
		}
	}

	// **Preorder Traversal**: Root → Left → Right
	public static void preorder(Node root) {
		if (root == null) {
			return; // Base case: return if node is null
		}
		System.out.println(root.data); // Print the root node's data
		preorder(root.left); // Visit left subtree
		preorder(root.right); // Visit right subtree
	}

	// **Inorder Traversal**: Left → Root → Right
	public static void inOrder(Node root) {
		if (root == null) {
			return; // Base case: return if node is null
		}
		inOrder(root.left); // Visit left subtree
		System.out.print(root.data + " "); // Print the root node's data
		inOrder(root.right); // Visit right subtree
	}

	// **Postorder Traversal**: Left → Right → Root
	public static void postOrder(Node root) {
		if (root == null) {
			return; // Base case: return if node is null
		}
		postOrder(root.left); // Visit left subtree
		postOrder(root.right); // Visit right subtree
		System.out.print(root.data + " "); // Print the root node's data
	}

	// **Level Order Traversal**: Traverse tree level by level
	public static void levelOrder(Node root) {
		if (root == null) {
			return; // Base case: return if tree is empty
		}

		Queue<Node> q = new LinkedList<>(); // Queue for level order traversal
		q.add(root); // Add the root node
		q.add(null); // Add null as a marker for the end of the current level

		while (!q.isEmpty()) {
			Node currNode = q.remove(); // Remove the front node from the queue
			if (currNode == null) {
				System.out.println(); // Print newline to indicate level end
				if (q.isEmpty()) {
					break; // Exit if no more nodes to process
				} else {
					q.add(null); // Add a new level marker
				}
			} else {
				System.out.print(currNode.data + " "); // Print current node's data
				if (currNode.left != null) {
					q.add(currNode.left); // Add left child to the queue
				}
				if (currNode.right != null) {
					q.add(currNode.right); // Add right child to the queue
				}
			}
		}
	}

	// **Count of Nodes**: Returns the total number of nodes in the tree
	public static int countOfNode(Node root) {
		if (root == null) {
			return 0; // Base case: no nodes in a null tree
		}
		int leftNodes = countOfNode(root.left); // Count nodes in the left subtree
		int rightNodes = countOfNode(root.right); // Count nodes in the right subtree
		return leftNodes + rightNodes + 1; // Total nodes = left + right + root
	}

	// **Sum of Nodes**: Returns the sum of all nodes' values in the tree
	public static int SumOfNode(Node root) {
		if (root == null) {
			return 0; // Base case: no nodes to sum in a null tree
		}
		int leftSum = SumOfNode(root.left); // Sum of nodes in the left subtree
		int rightSum = SumOfNode(root.right); // Sum of nodes in the right subtree
		return leftSum + rightSum + root.data; // Total sum = left + right + root's data
	}

	// **Height of Tree**: Returns the height of the tree
	public static int HeightOfTree(Node root) {
		if (root == null) {
			return 0; // Base case: height of an empty tree is 0
		}
		int leftHeight = HeightOfTree(root.left); // Height of the left subtree
		int rightHeight = HeightOfTree(root.right); // Height of the right subtree
		return Math.max(leftHeight, rightHeight) + 1; // Max height + root
	}

	// **Diameter of Tree** (Simple Version): Longest path between two nodes
	public static int DiameterOfTree(Node root) {
		if (root == null) {
			return 0; // Base case: no diameter for an empty tree
		}
		int diam1 = DiameterOfTree(root.left); // Diameter of left subtree
		int diam2 = DiameterOfTree(root.right); // Diameter of right subtree
		int diam3 = HeightOfTree(root.left) + HeightOfTree(root.right) + 1; // Path through root
		return Math.max(diam3, Math.max(diam1, diam2)); // Max diameter
	}

	// **Optimized Diameter Calculation**: Combines height and diameter in one
	// method
	static class TreeInfo {
		int ht; // Height of the tree
		int diam; // Diameter of the tree

		public TreeInfo(int ht, int diam) {
			this.ht = ht;
			this.diam = diam;
		}
	}

	public static TreeInfo diameter2(Node root) {
		if (root == null) {
			return new TreeInfo(0, 0); // Return 0 height and diameter for null tree
		}
		TreeInfo left = diameter2(root.left); // Info for left subtree
		TreeInfo right = diameter2(root.right); // Info for right subtree
		int myHeight = Math.max(left.ht, right.ht) + 1; // Height = max of left and right + root
		int diam1 = left.diam; // Diameter of left subtree
		int diam2 = right.diam; // Diameter of right subtree
		int diam3 = left.ht + right.ht + 1; // Path through root
		int myDiam = Math.max(Math.max(diam1, diam2), diam3); // Max diameter
		return new TreeInfo(myHeight, myDiam); // Return height and diameter
	}

	// **Main Method**: Entry point of the program
	public static void main(String[] args) {
		int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 }; // Tree data

		BinaryTree tree = new BinaryTree(); // Create a BinaryTree instance
		Node root = tree.buildTree(nodes); // Build the tree using the data array

		// Uncomment each line below to test the respective method:

		System.out.println("Preorder Traversal");
		 preorder(root); // Preorder Traversal
		 
		 System.out.println("Inorder Traversal");
		 inOrder(root); // Inorder Traversal
		 
		 System.out.println("Postorder Traversal");
		 postOrder(root); // Postorder Traversal
		 
		 System.out.println("Levelorder Traversal");
		 levelOrder(root); // Level Order Traversal
		 
		 System.out.println(" Count of Nodes");
		 System.out.println(countOfNode(root)); // Count of Nodes
		 
		 System.out.println(" Sum of Nodes");
	System.out.println(SumOfNode(root)); // Sum of Nodes
	
	System.out.println("Height of the Tree");
		 System.out.println(HeightOfTree(root)); // Height of the Tree
		 
		 System.out.println("Simple Diameter");
		 System.out.println(DiameterOfTree(root)); // Simple Diameter
		 
		 System.out.println(" Optimized Diameter");
		System.out.println(diameter2(root).diam); // Optimized Diameter
	}
}
