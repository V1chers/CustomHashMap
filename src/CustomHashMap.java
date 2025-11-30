public class CustomHashMap<K, V> {

    private final Node<K, V>[] table;

    private final int size;

    public CustomHashMap() {
        size = 1024;
        table = (Node<K,V>[]) new Node[size];
    }

    public V get(K key) {
        if (key == null) {
            return null;
        }

        int index = key.hashCode() & size-1;
        Node<K, V> currentNode = table[index];

        while (true) {
            if (currentNode == null) {
                return null;
            }

            if (currentNode.getHash() == key.hashCode() && currentNode.getKey().equals(key)) {
                return currentNode.getValue();
            } else {
                currentNode = currentNode.getNext();
            }
        }
    }

    public V put(K key, V value) {
        if (key == null) {
            return null;
        }

        int index = key.hashCode() & size-1;
        Node<K, V> oldNode = table[index];
        Node<K, V> newNode = new Node<>(key, value);
        V oldValue;

        if (oldNode == null) {
            oldValue = null;
            table[index] = newNode;
        } else {
            oldValue = oldNode.getValue();
            boolean continueCycle = true;
            Node<K, V> currentNode = oldNode;
            Node<K, V> previousNode = null;

            while (continueCycle) {
                if (currentNode == null) {
                    previousNode.setNext(newNode);
                    continueCycle = false;
                    continue;
                }

                if (currentNode.getHash() == key.hashCode() && currentNode.getKey().equals(key)) {
                    oldNode.setValue(value);
                    continueCycle = false;
                } else {
                    previousNode = currentNode;
                    currentNode = currentNode.getNext();
                }
            }
        }

        return oldValue;
    }

    public V remove(K key) {
        if (key == null) {
            return null;
        }

        int index = key.hashCode() & size-1;
        Node<K, V> currentNode = table[index];
        Node<K, V> previousNode = null;

        while (true) {
            if (currentNode == null) {
                return null;
            }

            if (currentNode.getHash() == key.hashCode() && currentNode.getKey().equals(key)) {
                if (previousNode == null) {
                    table[index] = currentNode.getNext();
                } else {
                    previousNode.setNext(currentNode.getNext());
                }
                return currentNode.getValue();
            } else {
                previousNode = currentNode;
                currentNode = currentNode.getNext();
            }
        }
    }

    public Node<K, V>[] getTable() {
        return table;
    }
}
