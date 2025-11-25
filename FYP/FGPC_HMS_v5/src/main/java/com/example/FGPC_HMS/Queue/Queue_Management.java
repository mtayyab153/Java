package com.example.FGPC_HMS.Queue;

import com.example.FGPC_HMS.Queue.CustomQueue;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@ApplicationScope
public class Queue_Management {

    private Integer Limit_for_vip;

    private Integer vip_inserted_after;

    private boolean is_Priority_enqueue;

    private HashMap<String, CustomQueue> list;

    public Queue_Management() {
        this.list = new HashMap<>();
        this.vip_inserted_after = 3;
        this.is_Priority_enqueue = true;
        this.Limit_for_vip = 100;
    }

    public boolean add_queue(String title){
        if (list.get(title) == null){
            list.put(title,new CustomQueue(is_Priority_enqueue,vip_inserted_after,Limit_for_vip));
            return true;
        }else {
            return false;
        }
    }

    public boolean remove_queue(String title){
        if (list.get(title) != null){
            list.remove(title);
            return true;
        }else {
            return false;
        }
    }

    public CustomQueue get_queue(String title){
        CustomQueue queue = null;
        queue = list.get(title);
        if (queue != null){
            return queue;
        }else {
            return null;
        }
    }

    public List<String> display_list_queue(){
        List<String> list1 = new ArrayList<>();
        for(Map.Entry<String,CustomQueue> queueEntry : list.entrySet()){
            list1.add(queueEntry.getKey());
        }
        return list1;
    }

    public Integer no_of_queue_in_list(){
        return list.size();
    }

    public List<Integer> get_element_of_queue(String title){
        CustomQueue queue = get_queue(title);
        if (queue != null){
            return queue.dispaly();
        }
        return null;
    }

    public void enqueue(String title,Integer token){
        CustomQueue queue = get_queue(title);
        if (queue != null){
            queue.enqueue(token);
        }
    }

    public Integer dequeue(String title){
        CustomQueue queue = get_queue(title);
        if (queue != null){
            return queue.dequeue();
        }
        else {
            return -1;
        }

    }

}

