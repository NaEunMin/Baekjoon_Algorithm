import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    static char[] str;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(br.readLine());
            str = st.nextToken().toCharArray();
            findPassword();
        }
    }

    private static void findPassword() {
        Stack<Character> left = new Stack<>();
        Stack<Character> right = new Stack<>();
        for (int i = 0; i < str.length; i++) {
            if (str[i] == '<') {
                if (!left.isEmpty()) {
                    char temp = left.pop();
                    right.push(temp);
                } else {
                    continue;
                }
            } else if (str[i] == '>') {
                if (!right.isEmpty()) {
                    char temp = right.pop();
                    left.push(temp);
                } else {
                    continue;
                }
            } else if (str[i] == '-') {
                if (!left.isEmpty()) {
                    left.pop();
                } else {
                    continue;
                }
            } else{
                left.push(str[i]);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!left.isEmpty()) {
            right.push(left.pop());
        }

        while (!right.isEmpty()) {
            sb.append(right.pop());
        }
        System.out.println(sb);
    }
}