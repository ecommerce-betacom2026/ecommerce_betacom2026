
    alter table cart_items 
       drop constraint FKpcttvuq4mxppo8sxggjtn5i2c;

    alter table cart_items 
       drop constraint FK1re40cjegsfvw58xrkdp6bac6;

    alter table carts 
       drop constraint FKb5o626f86h46m4s7ms6ginnop;

    alter table order_items 
       drop constraint FKbioxgbv59vetrxe0ejfubep1w;

    alter table order_items 
       drop constraint FKocimc7dtr037rh4ls4l95nlfi;

    alter table orders 
       drop constraint FK32ql8ubntj5uh44ph9659tiih;

    alter table payments 
       drop constraint FK81gagumt0r8y3rmudcgpbk42l;

    alter table products 
       drop constraint FKog2rp4qthbtt2lfyhfo32lsw9;

    alter table ratings 
       drop constraint FK228us4dg38ewge41gos8y761r;

    alter table ratings 
       drop constraint FKb3354ee2xxvdrbyq9f42jdayd;

    drop table cart_items;

    drop table carts;

    drop table categories;

    drop table order_items;

    drop table orders;

    drop table payments;

    drop table products;

    drop table ratings;

    drop table users;
