package com.example.chat_demo.entity;

import com.baomidou.mybatisplus.annotation.TableName;

@TableName("messages")
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String sender;
    private String content;

}
