public class Booking {
    private long bookingId;
    private String customerName;
    private String roomType;
    private datetime checkinDate;
    private datetime checkoutDate;
    private int totalPrice;
    private String status;

    public Booking(){
    }
    public Booking(long bookingId,String customerName,
                   String roomType, datetime checkinDate
                   datetime checkoutDate,int totalPrice,
                   String status){
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public long getBookingId() {
        return bookingId;
    }
    public void setBookingId(long bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public datetime getCheckinDate() {
        return checkinDate;
    }
    public void setCheckinDate(datetime checkinDate) {
        this.checkinDate = checkinDate;
    }

    public datetime getCheckoutDate() {
        return checkoutDate;
    }
    public void setCheckoutDate(datetime checkoutDate) {
        this.checkoutDate = checkoutDate;
    }

    public int getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
