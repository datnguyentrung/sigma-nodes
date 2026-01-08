package com.dat.poomsae_1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> players = List.of("Dat", "Tuan", "Nam", "Hai", "Son");

        // 1. Tính toán cấu trúc khung
        int capacity = PerfectTreeMath.getCapacity(players.size()); // Ra 8
        int treeSize = 2 * capacity - 1; // Ra 15

        System.out.println("Cây sẽ có " + treeSize + " node. Người chơi điền từ index " + (capacity - 1));

        // 2. Map người chơi vào cây (chỉ là khái niệm, không cần build object nếu không thích)
        // Ví dụ: Muốn biết "Hai" (index 3 trong list) nằm đâu trên cây?
        int treeIndex = PerfectTreeMath.getLeafIndex(3, capacity);
        // treeIndex = (8 - 1) + 3 = 10

        // 3. Muốn biết trận đấu của "Hai" diễn ra ở node nào?
        int matchIndex = PerfectTreeMath.getParent(treeIndex);
        // matchIndex = (10 - 1) / 2 = 4

        // 4. Muốn biết đối thủ của "Hai"?
        int leftChildOfMatch = PerfectTreeMath.getLeftChild(matchIndex); // 9
        int rightChildOfMatch = PerfectTreeMath.getRightChild(matchIndex); // 10

        int opponentTreeIndex = (leftChildOfMatch == treeIndex) ? rightChildOfMatch : leftChildOfMatch;
        // opponentTreeIndex = 9.

        // Check xem 9 là ai:
        int opponentListIndex = 9 - (capacity - 1); // = 2 -> Là "Nam"
    }
}
