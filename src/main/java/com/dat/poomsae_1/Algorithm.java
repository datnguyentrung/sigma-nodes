package com.dat.poomsae_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Algorithm {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) list.add(i);

        TreeBuilder builder = new TreeBuilder();
        Node root = builder.build(list, null, 0);

        printTree(root, 0);

        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.print("Enter number: ");
            int n = sc.nextInt();
            if (n == -1) break;
            System.out.println(TreeBuilder.getNodeById(n));
        }
    }

    public static void printTree(Node node, int level) {
        if (node == null) return;
//        if (node.getList().size() <= 1) {
//            System.out.println("  ".repeat(level) + "Node " + node.getNodeId() + ": " + node.getList() + "- " + node.getParentId());
//        }
        System.out.println("  ".repeat(level) + "Node " + node.getNodeId() + ": " + node.getList() + "- " + node.getParentId() + "  ".repeat(level) + "Level " + node.getLevel());
        printTree(node.getLeft(), level + 1);
        printTree(node.getRight(), level + 1);
    }
}
