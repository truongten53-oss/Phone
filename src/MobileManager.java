import java.io.*;
import java.util.*;

public class MobileManager {
    private List<Mobile> mobileList = new ArrayList<>();
    private final String FILE_PATH = "data/mobiles.csv";

    public MobileManager() {
        loadFromFile();
    }

    public void addMobile(Mobile m) {
        mobileList.add(m);
        saveToFile();
    }

    public void displayAll() {
        if (mobileList.isEmpty()) System.out.println("Danh sach trong!");
        else mobileList.forEach(System.out::println);
    }

    public void deleteMobile(int id) throws NotFoundProductException {
        Mobile found = mobileList.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
        if (found == null) throw new NotFoundProductException("ID dien thoai khong ton tai.");

        System.out.print("Xac nhan xoa (Yes/No): ");
        if (new Scanner(System.in).nextLine().equalsIgnoreCase("Yes")) {
            mobileList.remove(found);
            saveToFile();
            System.out.println("Da xoa thanh cong!");
        }
    }

    public void search(String keyword) {
        mobileList.stream()
                .filter(m -> String.valueOf(m.getId()).contains(keyword) || m.getName().toLowerCase().contains(keyword.toLowerCase()))
                .forEach(System.out::println);
    }

    public int getNextId() {
        return mobileList.isEmpty() ? 1 : mobileList.get(mobileList.size() - 1).getId() + 1;
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Mobile m : mobileList) pw.println(m.toCSV());
        } catch (IOException e) { System.out.println("Loi ghi file."); }
    }

    private void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d[d.length - 1].equals("Authentic"))
                    mobileList.add(new AuthenticMobile(Integer.parseInt(d[0]), d[1], Double.parseDouble(d[2]), Integer.parseInt(d[3]), d[4], Integer.parseInt(d[5]), d[6]));
                else
                    mobileList.add(new HandcarriedMobile(Integer.parseInt(d[0]), d[1], Double.parseDouble(d[2]), Integer.parseInt(d[3]), d[4], d[5], d[6]));
            }
        } catch (Exception e) { System.out.println("Loi doc file."); }
    }
}
