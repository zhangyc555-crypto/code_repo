package com.soft863.wx.service;

public interface IQYWeiXinLoginService {

    String verifyURLValidity(String msgSignature, String timestamp, String nonce, String echostr);
}
