package com.dat.poomsae_1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TreeBuilder {
    private static final Map<Integer, Node> nodeMap = new HashMap<>();
    private int counter = 0;

    public Node build(List<Integer> list, Integer parentId, int level) {
        Node node = new Node(counter++, list);
        node.setParentId(parentId);
        node.setLevel(level);
        nodeMap.put(node.getNodeId(), node);

        if (list.size() > 1) {
            int half = list.size() / 2;
            node.setLeft(build(
                    list.subList(0, half),
                    node.getNodeId(),
                    level + 1
            ));
            node.getLeft().setParent(node);

            node.setRight(build(
                    list.subList(half, list.size()),
                    node.getNodeId(),
                    level + 1
            ));
            node.getRight().setParent(node);
        } else {
            node.setData(list.getFirst());
        }
        return node;
    }

    public static Node getNodeById(int nodeId) {
        return nodeMap.get(nodeId);
    }
}
