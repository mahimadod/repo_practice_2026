package TreeNode;

import java.awt.*;
import java.util.HashMap;
import java.util.LinkedList;

public class ListNode  {
    int val;
    ListNode  next;
    ListNode child;
    ListNode (int val) { this.val = val; }

    //Reverse a Linked List.
    ListNode reverse(ListNode head){
        ListNode prev=null,curr=head,next;
        //1->2->3->4->5
        while(curr!=null){
           next=curr.next;
           curr.next=prev;
           prev=curr;
           curr=next;
        }
        return prev;
    }

    //Detect Cycle (Floyd's Algorithm).
    boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow)return true;
        }
        return false;
    }

    //Q3: Find Middle Element.
    ListNode findMiddle(ListNode head){
        ListNode slow = head, fast = head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    // Merge Two Sorted Lists.
    ListNode mergeTwoLists(ListNode l1, ListNode l2){
        ListNode li1=l1;
        ListNode li2=l2;
        ListNode res=new ListNode(0);
        ListNode curr=res;
        while(li1!=null && li2!=null){
            if(li1.val<li2.val){
                curr.next=new ListNode(li1.val);
                curr=curr.next;
                li1=li1.next;
            }else {
                curr.next=new ListNode(li2.val);
                curr=curr.next;
                li2=li2.next;
            }
        }
        if(li1!=null) {
            curr.next=li1;
        }

        if(li2!=null){
            curr.next=li2;
        }
        return res.next;
    }

    //Remove Nth Node From End.
    ListNode removeNthFromEnd(ListNode head, int n){

        ListNode dummy = new ListNode(0);
        ListNode left=dummy,right=dummy;
        dummy.next = head;
        for(int i=0;i<n;i++){
            right=right.next;
        }

        while(right != null){
            left=left.next;
            right=right.next;
        }

        left.next=left.next.next;
        return dummy.next;
    }

    //Add Two Numbers.
    ListNode addTwoNumbers(ListNode l1, ListNode l2){
        ListNode li1=l1;
        ListNode li2=l2;
        ListNode dummy=new ListNode(0);
        ListNode res=dummy;
        int carry=0;
        while(li1!=null || li2!=null || carry!=0){
            int sum=0;
            if (li1!=null){
                sum=sum+li1.val;
                li1=li1.next;
            }

            if (li2!=null){
                sum=sum+li2.val;
                li2=li2.next;
            }

            if(carry!=0){
                sum=sum+carry;
            }

            res.next=new ListNode(sum%10);
            res=res.next;
            carry=sum/10;

        }

        return dummy.next;
    }

    //Flatten a Multilevel Linked List.
    ListNode flatten(ListNode head){
        ListNode curr=head;
        while(curr!=null){
            if(curr.child!=null){
                ListNode child=flatten(curr.child);
                ListNode tail=child;
                while(tail.next!=null){
                    tail=tail.next;
                }

                tail.next=curr.next;
                curr.next=child;
                curr.child = null;
            }
            curr=curr.next;
        }
        return  head;
    }
}

class Node{
    int key,val;
    Node prev, next;
    Node(int key,int value){
        this.key=key;
        this.val=value;
    }
}
//LRU Cache
class LRUCache {

    HashMap<Integer, Node> map;
    Node head,tail;
    int capacity;

    LRUCache(int capacity) {
        map=new HashMap<>();
        head= new Node(0,0);
        tail= new Node(0,0);
        head.next=tail;
        tail.prev=head;
        this.capacity=capacity;
    }

    Node remove(Node node) {
        //        curr
        // next  1->2->3->4
        // prev  1<-2<-3<-4
        Node tempNext=node.next;
        Node tempPrev=node.prev;
        tempPrev.next= tempNext;
        tempNext.prev=tempPrev;
        return node;
    }

    void insertFront(Node node) {
        //        curr
        // next  null->1->2->3->4->null
        // prev  null<-1<-2<-3<-4<-null
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;

    }

    int get(int key){
        if(map.containsKey(key)){
            Node node =map.get(key);
            remove(node);
            insertFront(node);
            return node.val;
        }
        return -1;
    }

    void put(int key, int value){
      if(map.containsKey(key)) {
          Node exist=map.get(key);
          remove(exist);
          exist.val=value;
          insertFront(exist);
          map.put(key,exist);
      }else {
          Node node = new Node(key, value);
          map.put(key, node);
          insertFront(node);
      }
        if(capacity< map.size()) {
            Node last=tail.prev;
            map.remove(last.key);
            remove(last);
        }
    }
}
