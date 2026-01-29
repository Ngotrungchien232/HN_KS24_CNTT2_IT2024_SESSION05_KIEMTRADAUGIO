import java.util.Scanner;

public class HN_KS24_CNTT2_IT203_NGOTRUNGCHIEN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] students = new String[100];
        int size = 0;

        // Chuỗi định dạng
        String regex = "^B\\d{7}$";
        int choice;
        // sử dụng vòng lặp do while
        do {
            System.out.println("QUẢN LÝ MSSV (HỆ THỐNG MENU)");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát chương trình");
            System.out.print("nhập lựa chọn của bạn: ");

            choice = sc.nextInt();
            // loại bỏ kí tự xuống dòng thừa
            sc.nextLine();

            switch (choice) {
                case 1:
                    // Kiểm tra xem danh sách có sinh viên nào không
                    if (size == 0) {
                        System.out.println("Danh sách hiện đang rỗng.");
                    } else {
                        for (int i = 0; i < size; i = i + 1) {
                            System.out.println((i + 1) + ". " + students[i]);
                        }
                    }
                    break;

                case 2:
                    // Kiểm tra nếu mảng đã đạt giới hạn 100 phần tử
                    if (size >= 100) {
                        System.out.println("Không thể thêm, mảng đã đầy!");
                        break;
                    }

                    String newID;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        newID = sc.nextLine().trim();
                        // Kiểm tra chuỗi nhập vào có khớp với định dạng Regex không
                        if (newID.matches(regex) == false) {
                            System.out.println("Lỗi: MSSV phải bắt đầu bằng B và có 7 chữ số.");
                        }
                    } while (newID.matches(regex) == false);

                    // Gán giá trị mới vào mảng và tăng biến size lên 1 đơn vị
                    students[size] = newID;
                    size = size + 1;
                    System.out.println("Thêm mới thành công.");
                    break;

                case 3:
                    // Nhập vị trí index cần thay đổi dữ liệu
                    System.out.print("Nhập vị trí cần sửa (index): ");
                    int editIndex = sc.nextInt();
                    sc.nextLine();

                    // Kiểm tra vị trí index có hợp lệ (nằm trong khoảng từ 0 đến size - 1)
                    if (editIndex >= 0 && editIndex < size) {
                        String updateID;
                        do {
                            System.out.print("Nhập mã mới cho vị trí " + editIndex + ": ");
                            updateID = sc.nextLine().trim();
                        } while (updateID.matches(regex) == false);

                        // Cập nhật giá trị mới tại vị trí người dùng đã chọn
                        students[editIndex] = updateID;
                        System.out.println("=> Cập nhật hoàn tất.");
                    } else {
                        System.out.println("=> Vị trí không hợp lệ!");
                    }
                    break;

                case 4:
                    // Nhập mã số sinh viên cụ thể mà người dùng muốn xóa
                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteID = sc.nextLine().trim();
                    int foundIndex = -1;

                    // Tìm kiếm vị trí của mã số cần xóa trong mảng
                    for (int i = 0; i < size; i = i + 1) {
                        if (students[i].equalsIgnoreCase(deleteID)) {
                            foundIndex = i;
                            break;
                        }
                    }

                    // Nếu tìm thấy mã số (foundIndex khác -1)
                    if (foundIndex != -1) {
                        for (int i = foundIndex; i < size - 1; i = i + 1) {
                            students[i] = students[i + 1];
                        }
                        students[size - 1] = null;
                        size = size - 1;
                        System.out.println("=> Đã xóa MSSV: " + deleteID);
                    } else {
                        System.out.println("=> Không tìm thấy mã này trong danh sách.");
                    }
                    break;

                case 5:
                    // Nhập từ khóa để tìm kiếm sinh viên
                    System.out.print("Nhập chuỗi ký tự tìm kiếm: ");
                    String keyword = sc.nextLine().toLowerCase();
                    boolean hasResult = false;

                    for (int i = 0; i < size; i = i + 1) {
                        if (students[i].toLowerCase().contains(keyword)) {
                            System.out.println("Kết quả: " + students[i]);
                            hasResult = true;
                        }
                    }

                    if (hasResult == false) {
                        System.out.println("Không tìm thấy MSSV nào chứa chuỗi này.");
                    }
                    break;

                case 0:

                    System.out.println("ban thoát chương trình...");
                    break;

                default:
                    // Xử lý khi người dùng nhập số không nằm trong Menu
                    System.out.println(" Lựa chọn không hợp lệ, vui lòng chọn lại");
            }
        } while (choice != 0);


        sc.close();
    }
}