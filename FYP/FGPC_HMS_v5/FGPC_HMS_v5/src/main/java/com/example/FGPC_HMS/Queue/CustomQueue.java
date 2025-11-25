package com.example.FGPC_HMS.Queue;

import java.util.ArrayList;
import java.util.List;

public class CustomQueue {


    private int length;
    private Node front, rear;

    private int Limit_for_vip;

    private int vip_inserted_after;

    private boolean is_Priority_enqueue;

    public CustomQueue(boolean is_Priority_enqueue,Integer vip_inserted_after,Integer Limit_for_vip){
        length = 0;
        front = rear = null;
        this.vip_inserted_after = vip_inserted_after;
        this.is_Priority_enqueue = is_Priority_enqueue;
        this.Limit_for_vip = Limit_for_vip;
    }

    public void enqueue(int data){
        if(data < Limit_for_vip && is_Priority_enqueue){
            Priority_enqueue(data);
        }else {
            Node node = new Node(data);
            if(isEmpty()){
                front = node;
            }else {
                rear.setNextNode(node);
            }
            rear = node;
            length++;
        }
    }

    private void Priority_enqueue(int data){
        Node node = new Node(data);
        Node tmp, tmp2;
        int size = this.size();
        boolean insert_at_end = true;
        boolean insert_normal = false;
        if(isEmpty()){
            front = node;
            rear = node;
        }else {
            tmp = front;

            if(size > vip_inserted_after){
                insert_at_end = false;
                tmp = tmp.getNextNode();
                tmp = tmp.getNextNode();

                if(tmp.getNextNode().getData() > Limit_for_vip){
                    insert_normal = true;
                }else{
                    while (tmp.getNextNode().getData() < Limit_for_vip){
                        if (tmp.getNextNode() != null){
                            tmp = tmp.getNextNode();
                        }
                        else {
                            insert_at_end = true;
                            break;
                        }
                    }
                    if(insert_at_end != true){
                        insert_normal = true;
                    }
                }
            }
            if(insert_at_end) {
                rear.setNextNode(node);
                rear = node;
            }
            if(insert_normal){
                tmp2 = tmp.getNextNode();
                tmp.setNextNode(node);
                node.setNextNode(tmp2);
            }
        }
        length++;
    }


    public int dequeue() {
        if(isEmpty()){
            return -1;
        }
        int result = front.getData();
        front = front.getNextNode();
        length--;
        if(isEmpty()){
            rear = null;
        }
        return result;
    }

    public  boolean isEmpty(){
        return length == 0;
    }

    public int size(){
        return length;
    }

    public List<Integer> dispaly(){
        Node tmp = front;
        List<Integer> list = new ArrayList<>();
        while (tmp != null){
            list.add(tmp.getData());
            tmp = tmp.getNextNode();
        }
        return list;
    }


}
