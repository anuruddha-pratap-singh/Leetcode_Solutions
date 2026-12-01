class Node{
    int key;
    int val;

    Node prev;
    Node next;

    Node(int key , int val){
        this.key = key;
        this.val = val;
    }
}
class LRUCache {
    HashMap<Integer , Node> hm;
    Node H;
    Node T;
    int cap;

    public LRUCache(int capacity) {
        hm = new HashMap<>();
        H = new Node(0,0);
        T = new Node(0,0);

        H.next = T;
        T.prev = H;

        cap = capacity;
    }
    
    public int get(int key) {
        if(!hm.containsKey(key)){
            return -1;
        }
        Node node = hm.get(key);
        int ans = node.val;

        // move to MRU position
        delete(node);
        add(node);

        return ans;
    }
    
    public void put(int key, int value) {
        Node rem = hm.get(key);
        if(rem == null){
            if(hm.size() == cap){
                Node lru = H.next;
                hm.remove(lru.key);
                delete(lru);
            }
            Node node = new Node(key,value);
            hm.put(key , node);
            add(node);
        }else{
            Node temp = delete(rem);
            rem.val = value;
            add(rem);
        }
    }

    public void add(Node node) { // add at MRU position
        Node last = T.prev;

        last.next = node;
        node.prev = last;

        node.next = T;
        T.prev = node;
    }

    public Node delete(Node node) { // deleting the node
        Node before = node.prev;
        Node after = node.next;

        before.next = after;
        after.prev = before;

        node.next = null;
        node.prev = null;

        return node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */