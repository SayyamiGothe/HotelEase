package com.hotel.config;

import com.twilio.Twilio;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.apache.logging.log4j.message.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static org.apache.logging.log4j.message.Message.*;

@Component
public class SendTextMessage {

@Value("${twilio.account.sid}")
    private String accountSid;

@Value("${twilio.auth.token}")
    private String authToken;
@Value("${twilio.phone.number}")
    private String fromPhoneNumber;

//post constrtcor twiwilio is intialised after that bean is fully created
@PostConstruct
public void init()
{
    if(accountSid==null || authToken==null)
    {
        throw new IllegalArgumentException("Twillio credentials are missing");
    }

    Twilio.init(accountSid,authToken);

}

//method to send text message
public  void sendTextMessage(String toPhoneNumber,String customerName)
{
    String toPhoneNumberString="+91" + toPhoneNumber;

    //send meassage content
     String messageBodyContent=String.format("Dear %s Thank you for choosing us !! your rooms are ready to go",customerName
     );

     //craete and send text meassage
//   Message message=Message.creator(new PhoneNumber(toPhoneNumberString),new PhoneNumber(fromPhoneNumber),messageBodyContent)
//           .create();

   //test message sent or not
    System.out.println("SMS has been sent");
}





}
