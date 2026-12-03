class Node{
    int key;
    int val;

    Node next;
    Node pre;

    Node(int key , int val){
        this.key = key;
        this.val = val;
    }
}
class LRUCache {
    HashMap<Integer,Node> hm;
    Node H;
    Node T;
    int cap;

    public LRUCache(int capacity) {
        hm = new HashMap<>();
        H = new Node(0,0);
        T = new Node(0,0);
        cap = capacity;

        H.next = T;
        T.pre = H;
    }
    
    public int get(int key) {
        if(!hm.containsKey(key)){
            return -1;
        }
        Node node = hm.get(key);

        delete(node);
        add(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        Node rem = hm.get(key);
        if(rem == null){
            if(hm.size() == cap){
                Node lru = H.next;
                hm.remove(lru.key);
                delete(lru);
            }
            Node newNode = new Node(key,value);
            hm.put(key , newNode);
            add(newNode);
        }else{
            delete(rem);
            rem.val = value;
            add(rem);
        }
    }

    public void add(Node node) {
        Node last = T.pre;

        last.next = node;
        node.pre = last;

        node.next = T;
        T.pre = node;
    }

    public void delete(Node node) {
        Node after = node.next;
        Node before = node.pre;

        before.next = after;
        after.pre = before;
        

        node.next = null;
        node.pre = null;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */