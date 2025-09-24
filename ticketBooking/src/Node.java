public class Node {

    private Ticket ticket ;

    private  Node nextNode;


    Node (Ticket ticket){//is there is only data and no next node
        this(ticket,null);
    }

    Node (Ticket ticket,Node nextNode){ // if tere is both data and next node
        this.ticket=ticket;
        this.nextNode=nextNode;
    }


    public Node getNextNode(){
        return nextNode;
    }

    public void setNextNode(Node nextNode){
        this.nextNode=nextNode;

    }

    public Ticket getTicket(){
        return ticket;
    }

    public void setTicket(Ticket ticket){
        this.ticket=ticket;
    }



}
