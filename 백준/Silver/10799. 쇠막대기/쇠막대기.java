import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        char[] str = st.nextToken().toCharArray();
        Stack<Character> stack = new Stack<>();
        char prev = 0;
        int count = 0;
        for (int i = 0; i < str.length; i++) {
            if (str[i] == '(') { // 괄호가 '(' 일때는 반드시 push
                stack.push(str[i]);
                prev = str[i];
            } else if (str[i] == ')') {
                if (prev == '(') { // 레이저를 완성한 상황
                    prev = str[i];
                    stack.pop();
                    count += stack.size(); // 남은 ( 괄호의 수 만큼 조각 수를 더함
                } else if (prev == ')') { // 막대기 하나를 완성한 상황
                    prev = str[i];
                    stack.pop();
                    count++; // 막대기 하나를 자른 것이므로 조각이 한 개 더 나올 것이다
                }
            }
        }
        System.out.println(count);
    }
}