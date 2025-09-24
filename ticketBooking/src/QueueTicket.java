public class QueueTicket {



    //this class represents when someone books ticket they'll basically wait in the queue to ensure that no gets to book seats before the other
    private Node front;
    private Node rear;


    QueueTicket(){

    }

     public void queue(Node node){

        if(front==null){
            front=node;
        }

        else{
            rear.setNextNode(node);
            rear= rear.getNextNode();
        }

     }

     public Node dequeue(Node node){

        if (front.getNextNode()==null)
        {
            Node temp = front;
            front =null;
            return temp;
        }

        //else

         Node temp = front;
         front=front.getNextNode();
         return temp;

     }


     public boolean isEmpty(){return front==null;}




}
