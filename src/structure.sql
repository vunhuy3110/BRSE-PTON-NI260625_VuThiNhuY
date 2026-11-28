create database db_hotel_management;
use db_hotel_management;

create table room_bookings (
                               booking_id int auto_increment primary key,
                               customer_name varchar(100) not null  ,
                               room_type varchar(100) not null  ,
                               check_in_date datetime not null,
                               check_out_date datetime not null,
                               total_price double not null,
                               status varchar(30) not null
);

delimiter //
# lấy danh sách tất cả các phiếu đặt phòng
create procedure sp_get_all_booking()
begin select * from room_bookings;
end//

# thêm mới một phiếu đặt phòng
create procedure sp_add_booking(
    in p_customer_name varchar(100),
    in p_room_type varchar(100),
    in p_check_in_date datetime ,
    in p_check_out_date datetime ,
    in p_total_price double ,
    in p_status varchar(30)
)
begin insert into room_bookings (
    customer_name,
    room_type ,
    check_in_date ,
    check_out_date,
    total_price,
    status)
          value(p_customer_name,
       p_room_type,
       p_check_in_date,
       p_check_out_date,
       p_total_price,
     p_status );
end//

# lấy danh sách phiếu đặt phòng theo loại phòng room_type
create procedure sp_get_booking_by_room_type(
    in p_room_type varchar(100))
begin select * from room_bookings
      where lower(room_type) like concat('%',lower(p_room_type),'%')
end//

# cập nhật thông tin phiếu đặt phòng theo booking_id
create procedure sp_update_booking(
    in p_booking_id int,
    in p_customer_name varchar(100),
    in p_room_type varchar(100),
    in p_check_in_date datetime,
    in p_check_out_date datetime,
    in p_total_price double,
    in p_status varchar(30)
)
begin update room_bookings set
                               customer_name  = p_customer_name,
                               room_type = p_room_type ,
                               check_in_date = p_check_in_date ,
                               check_out_date = p_check_out_date  ,
                               total_price = p_total_price ,
                               status = p_status;
where booking_id = p_booking_id  ;
end//

# xóa phiếu đặt phòng theo booking_id
create procedure sp_delete_booking(
    in p_booking_id)
begin delete from room_bookings
      where booking_id = p_booking_id;
end//

# tìm kiếm phiếu đặt phòng theo tên khách hàng
create procedure sp_search_by_customer_name(
    in p_customer_name varchar(100))
begin select * from room_bookings
      where lower(customer_name) like
            concat ('%',lower(p_customer_name),'%');
end//
delimiter;