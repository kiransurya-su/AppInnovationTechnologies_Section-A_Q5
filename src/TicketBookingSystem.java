class TicketCounter{
    private int availableTickets;
    TicketCounter(int tickets){
        this.availableTickets=tickets;
    }
    // synchronising the only one thread can booking at one time
    public synchronized void bookingTicket(String username, int ticketRequested){
        System.out.println(username+" trying to book "+ ticketRequested);
        if(ticketRequested <=availableTickets){
            System.out.println("Booking successful for "+username);
            availableTickets=availableTickets- ticketRequested;
            System.out.println("Remaining tickets: "+availableTickets);
        }else{
            System.out.println("Sorry "+username+", not enough tickets available. ");
        }
        System.out.println("--------------------------------");
    }
}
// thread is representing the user
class UserBookingThread extends Thread{
    TicketCounter counter;
    String username;
    int tickets;
    UserBookingThread(TicketCounter counter,String username,int tickets){
        this.counter=counter;
        this.username=username;
        this.tickets=tickets;
    }
    public void run(){
        counter.bookingTicket(username,tickets);
    }
}
public class TicketBookingSystem {
    public static void main(String[] args) {
        TicketCounter counter=new TicketCounter(5);
        UserBookingThread u1 = new UserBookingThread(counter,"Kiran Surya",2);
        UserBookingThread u2 = new UserBookingThread(counter,"Sathyavaan",3);
        UserBookingThread u3 = new UserBookingThread(counter,"Rocky",2);
        UserBookingThread u4 = new UserBookingThread(counter,"Gandhi Mahaan",1);

        // starting the threads
        u1.start();
        u2.start();
        u3.start();
        u4.start();

    }
}
