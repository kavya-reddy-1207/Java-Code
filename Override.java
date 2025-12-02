class Calc {
    public int add(int n1, int n2)
    {
        return n1 + n2;
    }
}

//AdvCalc overriding Calc  
class AdvCalc extends Calc {
 public int add(int n1, int n2)
    {
        return n1 + n2 + 1;
    }
}

public class Override {
    public static void main (String args[]){
        AdvCalc obj = new AdvCalc();
        int r1 = obj.add(12,28);
        System.out.println(r1);
    }
}