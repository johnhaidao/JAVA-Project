import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

//考勤系统
public class AttendanceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> employeeName = new HashSet<>();//总体员工人员名单
//      名单初始化
        employeeName.add("赵本山");
        employeeName.add("李连杰");
        employeeName.add("马云");

        Map<String, LocalDateTime> checkInMap = new HashMap<>();//员工签到时间表
        Map<String, LocalDateTime> checkOutMap = new HashMap<>();//员工签退时间表
        Set<String> currentDateAttendanceRecords = new HashSet<>();//当日已经签到或已经签到和签退人员名单
        Map<LocalDate, Set<String>> AttendanceTable = new HashMap<>();//总体签到表
        LocalDate today = LocalDate.now();

        while (true) {
            //1.打印菜单
            System.out.println("员工考勤系统");
            System.out.println("0----退出");
            System.out.println("1----签到");
            System.out.println("2----签退");
            System.out.println("3----显示考勤信息");
            System.out.println("4----显示全部员工");

            int n = sc.nextInt();
            sc.nextLine();
            if (n == 0) { //2.退出
                break;

            } else if (n == 1) { //3.签到
                System.out.println("请输入要签到的员工姓名");
                String name = sc.nextLine();
                if (employeeName.contains(name)) {//判断是否为公司员工

                    if (checkInMap.containsKey(name)) { //判断重复签到
                        System.out.println("已经签到过了");
                    } else {
                        checkInMap.put(name, LocalDateTime.now());
                        currentDateAttendanceRecords.add(name);//记录签到时间
                        AttendanceTable.put(today, currentDateAttendanceRecords);//记录当日至少签到人员
                        System.out.println(name + "签到成功");
                    }
                } else {
                    System.out.println("不存在该员工");
                }
            } else if (n == 2) { //4.签退
                System.out.println("请输入要签退的员工姓名");
                String name = sc.nextLine();
                if (employeeName.contains(name)) {
                    if (checkInMap.containsKey(name)) { //签退的前提是签到
                        checkOutMap.put(name, LocalDateTime.now());
                        System.out.println(name + "签退成功");
                    } else {
                        System.out.println("你没有签到，不能签退");
                    }
                } else {
                    System.out.println("不存在该员工");
                }
            } else if (n == 3) {
                System.out.println("请输入要查找的日期（yyyyMMdd），今天直接回车");
                String date = sc.nextLine();
                if (date.isEmpty()) {//回车为查询当日记录
                    if (AttendanceTable.containsKey(today)) {
                        PrintRecords(checkInMap, checkOutMap, AttendanceTable, today);//打印签到记录
                    } else {
                        System.out.println("没有员工考勤记录");
                    }
                } else {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
                    LocalDate searchDate = LocalDate.parse(date, formatter);
                    if (AttendanceTable.containsKey(searchDate)) {
                        PrintRecords(checkInMap, checkOutMap, AttendanceTable, searchDate);
                    } else {
                        System.out.println("没有员工考勤记录");
                    }
                }
            } else if (n == 4) { //5.打印员工信息
                for (String name : employeeName) {
                    System.out.println(name);
                }
            }
        }

    }

    public static void PrintRecords(Map<String, LocalDateTime> checkInMap, Map<String, LocalDateTime> checkOutMap, Map<LocalDate, Set<String>> attendanceTable, LocalDate searchDate) {
        Set<String> nameSet = attendanceTable.get(searchDate);//获取当日至少签到的人员名单
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        for (String name : nameSet) {
            String checkInTime = checkInMap.get(name).format(formatter);
            String checkOutTime = "";
            if (checkOutMap.containsKey(name)) { //判断员工是否签退
                checkOutTime = checkOutMap.get(name).format(formatter);
            }
            System.out.println(name + "签到时间为" + checkInTime + "," + "签退时间为" + checkOutTime);
        }
    }
}
