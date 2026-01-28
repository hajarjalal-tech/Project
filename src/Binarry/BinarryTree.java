package BinarryTree;

public class BinarryTree {
    private Node root;

    public BinarryTree(int rootValue){
        root=new Node(rootValue,null,null);
    }

    private void insert(Node newNode , Node rnode){
        if(newNode.getValue()> rnode.getValue()){
            if(rnode.getRight()==null)
                rnode.setRight(newNode);
            else
                insert(newNode ,rnode.getRight());
        }

        else if(newNode.getValue()< rnode.getValue()){
            if(rnode.getLeft()==null)
                rnode.setLeft(newNode);
            else
                insert(newNode ,rnode.getLeft());
        }

        else
            System.out.println("duplicated value not allowed");

    }

    public void insertNode(int value){
        Node newNode=new Node(value,null,null);
        insert(newNode, root);
    }


    private boolean search(int svslue,Node rnode){
        if(rnode==null)return false;
        if (svslue>rnode.getValue()){
            return search(svslue,rnode.getRight());
        }
        else if(svslue<rnode.getValue()) {
            return search(svslue,rnode.getLeft());
        }
        else return true;
    }

    public boolean searchNode(int value){
        search(value,root);
        return false;
    }





    class Node{
        private int value;
        private Node left;
        private Node Right;

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            Right = right;
        }

        public Node getLeft() {
            return left;
        }

        public void setLeft(Node left) {
            this.left = left;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public Node getRight() {
            return Right;
        }

        public void setRight(Node right) {
            Right = right;
        }
    }
}
