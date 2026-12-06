class tooLongAddition extends Exception{
    tooLongAddition(String msg){
        super(msg);
    }
}

class Exception1{
    public static void main(String[] args) {
        int a = 600,b =900;
        try{
            int sum = a + b;
            if (sum > 1000){
                throw new tooLongAddition("too long addition");
            }
            System.out.println(sum);
        }catch(tooLongAddition e)
        {
            System.out.println(e.getMessage());
        }
    }
}