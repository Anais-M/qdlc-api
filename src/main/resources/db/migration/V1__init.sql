create table game
(
    game_master_id integer      not null,
    deleted        bit          not null,
    nb_players     integer      not null,
    id             bigint       not null auto_increment,
    description    varchar(255),
    name           varchar(255) not null,
    created_at     datetime(6),
    updated_at     datetime(6),
    primary key (id)
) engine=InnoDB;

create table session
(
    game_id          bigint       not null,
    id               bigint       not null auto_increment,
    session_start_at datetime(6) not null,
    location         varchar(255) not null,
    created_at       datetime(6),
    updated_at       datetime(6),
    primary key (id)
) engine=InnoDB;

create table user
(
    id         integer      not null auto_increment,
    created_at datetime(6),
    updated_at datetime(6),
    email      varchar(100) not null,
    full_name  varchar(255) not null,
    password   varchar(255) not null,
    primary key (id)
) engine=InnoDB;

create table user_game
(
    user_id integer not null,
    game_id bigint  not null
) engine=InnoDB;

alter table user
    add constraint uk_user_email unique (email);

alter table game
    add constraint fk_game_game_master
        foreign key (game_master_id)
            references user (id);

alter table session
    add constraint fk_session_game
        foreign key (game_id)
            references game (id);

alter table user_game
    add constraint fk_user_game_user
        foreign key (user_id)
            references user (id);

alter table user_game
    add constraint fk_user_game_game
        foreign key (game_id)
            references game (id);
