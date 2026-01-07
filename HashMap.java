public class HashMap {

    Node[] bucket;

    HashMap(){
        bucket = new Node[100];
    }
    
    public int hash(int key){
        return Math.abs(key) % 100;
    }

    public void put(int key , int val){
        int index = hash(key);

        Node newNode = new Node(key, val, null);
        
        if(bucket[index] ==  null){
            bucket[index] = newNode;
            return;
        }

        Node current = bucket[index];

        while(current.next != null){
            if(current.key == key){
                current.val = newNode.val;
                return;
            }
            current = current.next;
        }

        if(current.key == key){
            current.val = newNode.val;
            return;
        }
        current.next = newNode;

        return;
    }

    public int get(int key){
    
        int index = hash(key);

        Node current = bucket[index];

        while(current != null){
            if(current.key == key){
                return current.val;
            }
            current = current.next;
        }

        return -1;
    }


    public void remove(int key){
        int index = hash(key);

        Node current = bucket[index];

        if(bucket[index] ==  null){
            return;
        }

        if(current.key == key){
            bucket[index]= bucket[index].next;
            return;
        }
        
        while(current.next != null){
            if(current.next.key == key){
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }

        
        return;
    }



    
}
