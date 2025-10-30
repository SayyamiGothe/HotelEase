package com.hotel.services;

import com.razorpay.RazorpayException;

public interface RazorpayService {


  public String  createOrder(Double amount, String currency,String paymentDescription) throws RazorpayException;

}
