package com.dat.poomsae_1;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Node {
    Integer nodeId;
    Integer parentId;
    Integer level;

    List<Integer> list;
    Integer data;
    boolean hasWon = false;

    Node parent;
    Node left;
    Node right;

    public Node(Integer nodeId, List<Integer> list) {
        this.nodeId = nodeId;
        this.list = list; // gán dữ liệu vào thuộc tính
    }

    @Override
    public String toString() {
        return "Node{id=" + nodeId + ", list=" + list + ", parentId=" + parentId + ", level=" + level + ", data=" + data + "}";
    }

    public void setHasWon(boolean value) {
        this.hasWon = value;
        if (value) {
            if (parent != null) {
                parent.setData(this.data);

                if (parent.left == this && parent.right != null) {
                    parent.right.hasWon = false;
                }

                if (parent.right == this && parent.left != null) {
                    parent.left.hasWon = false;
                }

                System.out.println("Node " + nodeId + " thắng -> cha "
                        + parent.nodeId + " reset nhánh còn lại");
            }
        }
    }
}
