interface Stack{
    void push(int x);
    void pop();
}
interface Queue{
    void insert(int x);
    void delete();
}
class StackQueue implements Stack,Queue{
    int stack[] = new int[5];
    int top = -1;

    int queue[] = new int[5];
    int front = 0; 
    int rear = -1;

    @Override 
    public void push(int x){
        if(top == 4){
            System.out.println("Stack Overflow");
        }else{
            stack[++top] = x;
            System.out.println("Pushed:"+x);
        }
    }

     @Override
    public void pop() {
        if(top == -1){
            System.out.println("Stack Overflow");
        }else{
            System.out.println("Popped:"+stack[top--]);
        }
    }

    @Override
    public void insert(int x) {
        if(rear == 4){
            System.out.println("queue is full");
        }else
        {
            queue[++rear] = x;
            System.out.println("Inserted:"+x);
        }
    }

    @Override
    public void delete() {
       if(front > rear){
        System.out.println("Stack is Empty");
       }else{
        System.out.println("Deleted:"+queue[front++]);
       }
    }

    public static void main(String[] args){

        StackQueue st = new StackQueue();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(50);

    }

   

}