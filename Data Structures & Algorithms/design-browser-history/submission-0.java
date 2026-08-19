class BrowserHistory {

    class Node {
        String val;
        Node prev;
        Node next;

        Node(String val) {
            this.val = val;
        }
    }

    Node head;
    Node tail;
    Node curr;

    public BrowserHistory(String homepage) {
        Node node = new Node(homepage);
        head = node;
        tail = node;
        curr = node;
    }

    public void visit(String url) {
       
        curr.next = null;
        tail = curr;

        Node newNode = new Node(url);
        newNode.prev = tail;
        tail.next = newNode;

        tail = newNode;
        curr = newNode;
    }

    public String back(int steps) {
        while (steps > 0 && curr.prev != null) {
            curr = curr.prev;
            steps--;
        }
        return curr.val;
    }

    public String forward(int steps) {
        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        return curr.val;
    }
}
/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */