create database if not exists pig_farm_archive
  default character set utf8mb4
  default collate utf8mb4_unicode_ci;

use pig_farm_archive;

set foreign_key_checks = 0;
drop table if exists outbound_records;
drop table if exists other_events;
drop table if exists transfer_events;
drop table if exists immunization_events;
drop table if exists pigs;
drop table if exists pig_batches;
drop table if exists catalog_items;
drop table if exists pens;
drop table if exists users;
set foreign_key_checks = 1;

create table users (
  id bigint primary key auto_increment,
  username varchar(64) not null unique,
  password_hash varchar(128) not null,
  real_name varchar(64) not null,
  role varchar(32) not null,
  status varchar(16) not null default 'ACTIVE',
  created_at datetime not null default current_timestamp
) engine=InnoDB;

create table pens (
  id bigint primary key auto_increment,
  code varchar(64) not null unique,
  name varchar(100) not null,
  type varchar(32) not null,
  capacity int not null,
  current_count int not null default 0,
  manager varchar(64),
  status varchar(16) not null default 'NORMAL',
  remark varchar(255),
  created_at datetime not null default current_timestamp,
  updated_at datetime not null default current_timestamp on update current_timestamp,
  index idx_pens_type(type),
  index idx_pens_status(status)
) engine=InnoDB;

create table catalog_items (
  id bigint primary key auto_increment,
  item_type varchar(16) not null,
  name varchar(100) not null,
  specification varchar(100),
  manufacturer varchar(100),
  usage_method varchar(255),
  unit_price decimal(12,2) not null default 0,
  enabled tinyint(1) not null default 1,
  unique key uk_item_type_name(item_type, name),
  index idx_items_type(item_type)
) engine=InnoDB;

create table pig_batches (
  id bigint primary key auto_increment,
  batch_no varchar(64) not null unique,
  entry_date date not null,
  breed varchar(64) not null,
  source varchar(100),
  initial_pen_id bigint,
  remark varchar(255),
  constraint fk_batch_pen foreign key (initial_pen_id) references pens(id)
) engine=InnoDB;

create table pigs (
  id bigint primary key auto_increment,
  ear_tag varchar(64) not null unique,
  gender varchar(8) not null,
  birth_date date not null,
  breed varchar(64) not null,
  father_line varchar(64),
  mother_line varchar(64),
  batch_id bigint,
  current_pen_id bigint,
  status varchar(16) not null default '在养',
  created_at datetime not null default current_timestamp,
  updated_at datetime not null default current_timestamp on update current_timestamp,
  constraint fk_pig_batch foreign key (batch_id) references pig_batches(id),
  constraint fk_pig_pen foreign key (current_pen_id) references pens(id),
  index idx_pigs_batch(batch_id),
  index idx_pigs_pen(current_pen_id),
  index idx_pigs_status(status)
) engine=InnoDB;

create table immunization_events (
  id bigint primary key auto_increment,
  pig_id bigint not null,
  catalog_item_id bigint,
  vaccine_name varchar(100) not null,
  event_date date not null,
  dose varchar(64),
  operator varchar(64),
  cost decimal(12,2) not null default 0,
  remark varchar(255),
  created_at datetime not null default current_timestamp,
  constraint fk_immune_pig foreign key (pig_id) references pigs(id),
  constraint fk_immune_item foreign key (catalog_item_id) references catalog_items(id) on delete set null,
  index idx_immune_date(event_date),
  index idx_immune_pig(pig_id)
) engine=InnoDB;

create table transfer_events (
  id bigint primary key auto_increment,
  pig_id bigint not null,
  source_pen_id bigint not null,
  target_pen_id bigint not null,
  transfer_date date not null,
  reason varchar(255),
  operator varchar(64),
  created_at datetime not null default current_timestamp,
  constraint fk_transfer_pig foreign key (pig_id) references pigs(id),
  constraint fk_transfer_source foreign key (source_pen_id) references pens(id),
  constraint fk_transfer_target foreign key (target_pen_id) references pens(id),
  index idx_transfer_date(transfer_date),
  index idx_transfer_pig(pig_id)
) engine=InnoDB;

create table other_events (
  id bigint primary key auto_increment,
  pig_id bigint not null,
  event_type varchar(32) not null,
  event_date date not null,
  detail varchar(500),
  operator varchar(64),
  cost decimal(12,2) not null default 0,
  created_at datetime not null default current_timestamp,
  constraint fk_other_pig foreign key (pig_id) references pigs(id),
  index idx_other_type(event_type),
  index idx_other_date(event_date),
  index idx_other_pig(pig_id)
) engine=InnoDB;

create table outbound_records (
  id bigint primary key auto_increment,
  pig_id bigint not null unique,
  outbound_date date not null,
  outbound_type varchar(16) not null,
  weight decimal(10,2) not null,
  sale_price decimal(10,2) not null default 0,
  destination varchar(120),
  income decimal(12,2) not null default 0,
  operator varchar(64),
  created_at datetime not null default current_timestamp,
  constraint fk_outbound_pig foreign key (pig_id) references pigs(id),
  index idx_outbound_date(outbound_date),
  index idx_outbound_type(outbound_type)
) engine=InnoDB;
