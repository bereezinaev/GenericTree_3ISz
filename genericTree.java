import java.util.ArrayList;
import java.util.List;

// Дерево с неограниченным числом потомков у каждого узла
public class GenericTree {
    // Один узел дерева
    static class Node {
        Object data;           // Данные узла
        List<Node> children;   // Список потомков

        public Node(Object data) {
            this.data = data;
            this.children = new ArrayList<>(); // Инициализация списка потомков
        }
    }

    // Корень дерева
    private Node root;

    // Конструктор дерева с передачей корня
    public GenericTree(Object rootData) {
        root = new Node(rootData);
    }

    // Добавление потомка к указанному узлу
    public void addChild(Node parent, Object childData) {
        Node child = new Node(childData);
        parent.children.add(child);
    }

    // Обход дерева методом DFS (глубины)
    public void printDFS(Node node) {
        if (node == null) return;
        System.out.print(node.data + " "); // Посещение текущего узла
        for (Node child : node.children) {
            printDFS(child);              // Переход к каждому ребёнку
        }
    }

    // Тестирование дерева
    public static void main(String[] args) {
        // Создание корневого узла
        GenericTree tree = new GenericTree("Root");

        // Добавление потомков
        Node root = tree.root;
        tree.addChild(root, "A");
        tree.addChild(root, "B");
        tree.addChild(root, "C");

        // Потомки узла A
        Node a = root.children.get(0);
        tree.addChild(a, "D");
        tree.addChild(a, "E");

        // Вывод дерева
        System.out.println("Дерево:");
        tree.printDFS(tree.root); // Выведет: Root A D E B C
    }
}