package com.ds.doublelinkedlist;

public class DDLNode {

    DDLNode head;

    private int data;
    private DDLNode prev;
    private DDLNode next;

    DDLNode(){
        this.head = null;
    }

    DDLNode(int data){
        this.data= data;
        this.prev = null;
        this.next = null;

    }

    //inserting in the midddle
    DDLNode(int data, DDLNode prev, DDLNode next){
        this.data = data;
        this.next = next;
        this.prev = prev;

    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public DDLNode getPrev() {
        return prev;
    }

    public void setPrev(DDLNode prev) {
        this.prev = prev;
    }

    public DDLNode getNext() {
        return next;
    }

    public void setNext(DDLNode next) {
        this.next = next;
    }

    public void append(int data ){
        DDLNode newNode = new DDLNode(data);
        if(head == null){
            this.head = newNode;
            return;
        }

        DDLNode last = head;
        while (last.next != null){
            last = last.next;
        }

        last.next = newNode;

        newNode.prev = last;


    }


    public void printList(){
        DDLNode current = head;
        while (current != null){
            System.out.println(current.getData());
            current = current.next;
        }
        System.out.println();
    }

}
