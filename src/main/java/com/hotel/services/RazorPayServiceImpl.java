package com.hotel.services;


import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import netscape.javascript.JSObject;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class RazorPayServiceImpl implements RazorpayService{

    //non changable api keys
    private static final String RAZORPAY_KEY_ID="   ";
    private static final String RAZORPAY_KEY_SECRET="";

    //client object
    private RazorpayClient razorpayClient;

    //CONSTRUCTOR
    public RazorPayServiceImpl() throws RazorpayException {
    this.razorpayClient=new RazorpayClient(RAZORPAY_KEY_ID,RAZORPAY_KEY_SECRET);
}

    @Override
    public String createOrder(Double amount, String currency, String paymentDescription) throws RazorpayException {

        JSONObject options=new JSONObject();

        options.put("amount", amount * 100);
        options.put("currency",currency);
        options.put("receipt","txn_12345");
        options.put("payment_capture",1);
        options.put("note",new JSONObject().put("description",paymentDescription));

        Order order=razorpayClient.orders.create(options);

        return order.toString();
    }
}
