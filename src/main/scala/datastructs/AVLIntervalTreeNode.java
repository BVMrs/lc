//package datastructs;
//
//public class AVLIntervalTreeNode {
//  long value;
//  long min;
//  long max;
//  int height;
//
//  AVLIntervalTreeNode left;
//  AVLIntervalTreeNode right;
//
//  AVLIntervalTreeNode(long value) {
//    this.value = value;
//  }
//
//  static int getHeight(AVLIntervalTreeNode node) {
//    if (node == null) return 0;
//    return 1 + Math.max(getHeight(node.left), getHeight(node.right));
//  }
//
//  static int getBalanceFactor(AVLIntervalTreeNode node) {
//    if (node == null) return 0;
//
//    return getHeight(node.right) - getHeight(node.left);
//  }
//
//  static long getMin(AVLIntervalTreeNode node) {
//    if (node.left == null) return node.value;
//    return getMin(node.left);
//  }
//
//  static long getMax(AVLIntervalTreeNode node) {
//    if (node.right == null) return node.value;
//    return getMax(node.right);
//  }
//
//  static void updateNode(AVLIntervalTreeNode node) {
//    node.height = getHeight(node);
//    node.min = getMin(node);
//    node.max = getMax(node);
//  }
//
//  AVLIntervalTreeNode rotateLeft(AVLIntervalTreeNode node){
//    AVLIntervalTreeNode x = node;
//    AVLIntervalTreeNode y = x.right;
//    AVLIntervalTreeNode T2 = y.left;
//
//    x.right = T2;
//    y.left = x;
//
//    updateNode(x);
//    updateNode(y);
//
//    return y;
//  }
//
//  AVLIntervalTreeNode rotateRight(AVLIntervalTreeNode node) {
//    AVLIntervalTreeNode y = node;
//    AVLIntervalTreeNode x = y.left;
//    AVLIntervalTreeNode T2 = x.right;
//
//    y.left = T2;
//    x.right = y;
//
//    updateNode(y);
//    updateNode(x);
//
//    return x;
//  }
//
//  AVLIntervalTreeNode rotateLeftRight(AVLIntervalTreeNode node) {
//    AVLIntervalTreeNode tmp = rotateLeft(node);
//    return rotateRight(node);
//  }
//
//  AVLIntervalTreeNode rotateRightLeft(AVLIntervalTreeNode node) {
//    AVLIntervalTreeNode tmp = rotateRight(node);
//    return rotateLeft(node);
//  }
//
//  static AVLIntervalTreeNode insert(AVLIntervalTreeNode root, int[] interval) {
//    if (root == null) return AVLIntervalTreeNode(interval);
//
//    if (interval[0] < root.value) root.left = insert(root.left, interval);
//    else if (interval[0] >= root.value) root.right = insert(root.right, interval);
//
//    if (interval[1] < root.start) root.left = insert(root.left, interval);
//    else if (interval[1] >= root.end) root.right = insert(root.right, interval);
//    else return root;
//
//    updateNode(root);
//
//    int BF = getBalanceFactor(root);
//
//    if (BF > 1)
//  }
//
//
//
//
//}