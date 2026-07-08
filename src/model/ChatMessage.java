package model;

import java.time.LocalDateTime;

public class ChatMessage {


    private String sender;
    private String message;
    private LocalDateTime time;



    public ChatMessage(
            String sender,
            String message
    ){

        this.sender = sender;
        this.message = message;
        this.time =
                LocalDateTime.now();

    }



    public String getSender(){

        return sender;
    }



    public String getMessage(){

        return message;
    }



    public LocalDateTime getTime(){

        return time;
    }



    @Override
    public String toString(){

        return sender
                + ": "
                + message
                + " ["
                + time
                + "]";

    }

}