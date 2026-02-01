import java.util.Stack;

public class StackReversal {

    // inserts x at the bottom of stack (using only push/pop >> recursion)
    private static void insertAtBottom(Stack<Integer> st, int x) {
        if (st.isEmpty()) {
            st.push(x);
            return;
        }
        int top = st.pop();
        insertAtBottom(st, x);
        st.push(top);
    }

    // Reverses the stack using recursion only
    public static void reverse(Stack<Integer> st) {
        if (st.isEmpty()) return;

        int top = st.pop();
        reverse(st);
        insertAtBottom(st, top);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Before: " + s); // [10, 20, 30, 40]
        reverse(s);
        System.out.println("After:  " + s); // [40, 30, 20, 10]
    }
}
