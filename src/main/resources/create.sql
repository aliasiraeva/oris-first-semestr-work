create table "user"
(
    id           serial primary key,
    phone_number varchar(12) not null unique,
    password     text        not null unique,
    check (length(phone_number) = 11 or length(phone_number) = 12)
);
create table session
(
    id      serial primary key,
    user_id bigint,
    token   text not null unique,
    foreign key (user_id) references "user" (id)
);
create table profile
(
    id         serial primary key,
    user_id    bigint,
    first_name varchar(30) not null,
    last_name  varchar(30) not null,
    birth_date date        not null,
    email      varchar(100),
    check (birth_date < now()),
    foreign key (user_id) references "user" (id)
);
create table room
(
    id      serial primary key,
    name    varchar(3)  not null,
    terms   varchar(10) not null,
    check (length(name) = 3),
    check (terms in ('large', 'medium', 'small') )
);
create table booking
(
    id              serial primary key,
    user_id         bigint,
    pet_name        varchar(30) not null,
    pet_category    varchar(10) not null,
    is_spayed       boolean     not null,
    pet_passport    text,
    additional_info text,
    booking_start   date        not null,
    booking_end     date        not null,
    room_id         bigint,
    price           int,
    check (pet_category in ('large', 'medium', 'small')),
    check (booking_end > booking_start and booking_start > now()),
    check (price > 0),
    foreign key (user_id) references "user" (id),
    foreign key (room_id) references room (id)
);
create table file_info
(
    storage_file_name   varchar(100)    primary key,
    original_file_name  varchar(100)    not null,
    type                varchar(30)     not null,
    "size"              bigint          not null
);
