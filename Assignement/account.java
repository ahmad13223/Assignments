package Assignement;

public class account {

    private int id;
    private double balanc;
    private double Balance;

    public account(double balance,int id){
        this.balanc=balance;
        this.id=id;
    }public double getbalance(){
        return balanc;
    }public int getid(){
        return id;}
    public void debit(double Debit){
        if(Debit>balanc){

            System.out.println("Errore");
            System.out.println("your balance is not enought to debit");
        }

        else {
            balanc=getbalance()- Debit;}}
    public void deposit(double Deposit){
        if(Deposit<0){



            System.out.println("Errore");
            System.out.println("number must be bigger than 0");
        }
        else{

            balanc= getbalance()+ Deposit;
        }}
}
