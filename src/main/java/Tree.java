/**
 * Klasa implementująca algorytm drzewa binarnego.
 * @author Mateusz Mikus
 */

public class Tree<T extends Comparable<T>> {

    /**
     * Wewnętrzna klasa reprezentująca pojedynczy węzel w strukturze drzewa.
     */
    private class Node {
        T value;
        Node left;
        Node right;

        Node(T val) {
            this.value = val;
            this.left = null;
            this.right = null;
        }
    }


    private Node root;

    /**
     * Konstruktor inicjalizujący puste drzewo.
     */
    public Tree() {
        this.root = null;
    }

    /**
     * Wstawia nowy element do drzewa.
     * @param value Wartość do wstawienia.
     * @return true, jeśli dodano element, false, jeśli już istnieje.
     */
    public synchronized boolean insert(T value) {
        Node newNode = new Node(value);

        if (root == null) {
            root = newNode;
            return true;
        }

        Node current = root;
        Node parent;

        while (true) {
            parent = current;

            if (value.compareTo(current.value) < 0) {
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    return true;
                }
            } else if (value.compareTo(current.value) > 0) {
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return true;
                }
            } else {
                return false;
            }
        }
    }


    /**
     * Przeszukuje strukturę drzewa w celu zlokalizowania zadanego elementu.
     * @param value Element poszukiwany
     * @return true w przypadku zlokalizowania węzła; false w przeciwnym razie 
     */
    public synchronized boolean search(T value) {
        Node current = root;

        while (current != null) {
            if (value.compareTo(current.value) < 0) {
                current = current.left;
            } else if (value.compareTo(current.value) > 0) {
                current = current.right;
            } else {
                return true;
            }
        }
        return false;
    }

    /**
     * Dokonuje usunięcie zadanego elementu.
     * @param value Element przeznaczony do usunięcia.
     */
    public synchronized boolean deleteNode(T value) {
        Node parent = null;
        Node current = root;

        while (current != null && value.compareTo(current.value) != 0) {
            parent = current;
            if (value.compareTo(current.value) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (current == null) {
            return false;
        }

        if (current.left != null && current.right != null) {
            Node successorParent = current;
            Node successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            current.value = successor.value;

            current = successor;
            parent = successorParent;
        }

        Node child;
        if (current.left != null) {
            child = current.left;
        } else {
            child = current.right;
        }

        if (parent == null) {
            root = child;
        } else if (parent.left == current) {
            parent.left = child;
        } else {
            parent.right = child;
        }
    return true;
    }


    /**
     * Metoda rekurencyjna tranformująca gałęzie drzewa do formy tekstowej.
     * @param node Referencja na analizowany węzeł.
     * @param level Stopień zagłębienia w hierarchii.
     * @param sb Obiekt łączący wyodrębnione wartości tekstowe.
     */
    private void drawPrivate(Node node, int level, StringBuilder sb) {
        if (node != null) {
            drawPrivate(node.right, level + 1, sb);
            for (int i =0; i < level; i++) {
                sb.append("|    ");
            }

            sb.append("|----");

            sb.append(node.value).append("\n");
            drawPrivate(node.left, level + 1, sb);
        }
    }

    /**
     * Metoda inicjujące pełne rysowanie struktury drzewa.
     * @return Ciąg reprezentujący hierarchię drzewa.
     */
    public synchronized String draw() {
        if (root == null) {
            return "Drzewo jest puste\n";
        }
        StringBuilder sb = new StringBuilder();
        drawPrivate(root, 0, sb);
        return sb.toString();
    }

}