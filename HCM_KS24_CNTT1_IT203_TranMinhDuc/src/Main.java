import java.util.*;
import java.util.regex.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        //Cau 1:Ung dung list & Set + Thuat Toan
        // Thong ke email theo domain (khong trung)

        //              abc@gmail.com
        //              ab.c@yahoo.com
        //             ab_c@gmail.com
        //             ab.c@gmail.com
        System.out.println("Nhap vao so luong email:"  );
         int n= sc.nextInt();
          List<String> list = new ArrayList<>();
         for (int i = 0; i <n; i++){
                 Matcher m = Pattern.compile("@gmail.com|@yahoo.com").matcher(sc.nextLine());
        while (m.find())
            list.add(m.group());
         }
        String s1 = sc.nextLine();
        {
            Set<String> set = new HashSet<>(list);
            if (set.isEmpty()) {
                System.out.println("Khong co email hop le");
            }else{
                System.out.println("Tong so email hop le:" + set.size());
            }
            Map<String, Integer> map1 = new HashMap<>();
            for (String e : set) {
                String domain = e.substring(e.indexOf("@") + 1);
                map1.put(domain, map1.getOrDefault(domain, 0) + 1);
            }
            for (String k : map1.keySet()) {
                System.out.println("Domain: " + k + " - So email dung: " + map1.get(k));
            }
        }





        // Cau 2: Ung dung map + Thuat Toan
        // Thong ke tu xuat hien trong van ban

        //      Java, java, Basic, basic, JAVA
        //      Java, java, Basic, basic, JAVA!

//        String s2 = sc.nextLine();
//        String search = sc.nextLine();
//        String[] words = s2.toLowerCase().replaceAll("[!?:;]", " ").split("\\s+");
//        Map<String, Integer> map2 = new HashMap<>();
//        for (String w : words) if( !w.isEmpty()) map2.put(w, map2.getOrDefault(w, 1) + 1);
//        int max = Collections.max(map2.values());
//        int min = Collections.min(map2.values());
//
//        for (String w : map2.keySet()) if(map2.get(w) == max);
//        System.out.println("Nhieu nhat: "+ max);
//        for (String w : map2.keySet()) if(map2.get(w) == min);
//        System.out.println("It nhat: "+ min);
//        System.out.println("So luong: "+ map2.size());
//



        // Cau 3: Ung dung Queue + Stack
        //Kiem tra chuoi doi xung

        //      radar
        //      Java 2024
        //      , . !

//        String s3 = sc.nextLine();
//        if(s3.matches(".*[,.!].*")){
//            System.out.println(" Loi: chuoi khong hop le");
//        }else{
//            s3 = s3.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
//            Stack<Character> st = new Stack<>();
//            Queue<Character> q = new LinkedList<>();
//            for (char c : s3.toCharArray()) {
//                st.push(c);
//                q.offer(c);
//            }
//            boolean isPalindrome = true;
//            while (!st.isEmpty() && !q.isEmpty()) {
//                if (st.pop() != q.poll()) isPalindrome = false;
//                break;
//            }
//            System.out.println(isPalindrome);

//        }

    }
}
