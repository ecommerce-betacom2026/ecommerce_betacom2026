
    set client_min_messages = WARNING;

    alter table if exists cart_items 
       drop constraint if exists FKpcttvuq4mxppo8sxggjtn5i2c;

    alter table if exists cart_items 
       drop constraint if exists FK1re40cjegsfvw58xrkdp6bac6;

    alter table if exists carts 
       drop constraint if exists FKb5o626f86h46m4s7ms6ginnop;

    alter table if exists order_items 
       drop constraint if exists FKbioxgbv59vetrxe0ejfubep1w;

    alter table if exists order_items 
       drop constraint if exists FKocimc7dtr037rh4ls4l95nlfi;

    alter table if exists orders 
       drop constraint if exists FK32ql8ubntj5uh44ph9659tiih;

    alter table if exists payments 
       drop constraint if exists FK81gagumt0r8y3rmudcgpbk42l;

    alter table if exists products 
       drop constraint if exists FKog2rp4qthbtt2lfyhfo32lsw9;

    alter table if exists ratings 
       drop constraint if exists FK228us4dg38ewge41gos8y761r;

    alter table if exists ratings 
       drop constraint if exists FKb3354ee2xxvdrbyq9f42jdayd;

    drop table if exists cart_items cascade;

    drop table if exists carts cascade;

    drop table if exists categories cascade;

    drop table if exists order_items cascade;

    drop table if exists orders cascade;

    drop table if exists payments cascade;

    drop table if exists products cascade;

    drop table if exists ratings cascade;

    drop table if exists users cascade;
