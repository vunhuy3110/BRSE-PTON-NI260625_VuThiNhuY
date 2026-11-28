import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final BookingDAO bookingDAO = new BookingDAO();
    public static void main(String[] args) {
        int choice;
        do {
            System.out.print("\n================= HOTEL BOOKING MANAGEMENT =================");
            System.out.print("1. Danh sách tất cả phiếu đặt phòng");
            System.out.print("2. Thêm mới phiếu đặt phòng");
            System.out.print("3. Cập nhật thông tin phiếu đặt phòng");
            System.out.print("4. Xóa phiếu đặt phòng");
            System.out.print("5. Tìm kiếm phiếu đặt phòng theo loại phòng");
            System.out.print("6. Tìm kiếm phiếu đặt phòng theo tên khách hàng");
            System.out.print("7. Thoát");
          choice = readInt("Enter your choice");
          switch (choice){
              case 1: viewAllBooking();
              break;
              case 2: addBooking();
                  break;
              case 3: updateBooking();
                  break;
              case 4: deleteBooking();
                  break;
              case 5: searchByRoom();
                  break;
              case 6: searchByCustomer();
                  break;
              case 7: System.out.println("Exiting");
                  break;
              default:
                  System.out.println("Invalid choice. Try again");
          }



        }
    }
