import java.util.*;
public class StockTradingPlatform {
    static class Stock { String symbol; long price; Stock(String s,long p){symbol=s;price=p;} }
    static class Transaction { String side,symbol; int quantity; long price; Transaction(String a,String b,int c,long d){side=a;symbol=b;quantity=c;price=d;} public String toString(){return side+" "+quantity+" "+symbol+" @ "+money(price);} }
    static class User { long cash=10000000; Map<String,Integer> holdings=new LinkedHashMap<>(); List<Transaction> history=new ArrayList<>(); }
    static String money(long p){return String.format(Locale.US,"INR %.2f",p/100.0);}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in); Random random=new Random(); User user=new User();
        Stock[] stocks={new Stock("TCS",350000),new Stock("INFY",150000),new Stock("RELIANCE",140000)};
        while(true){
            System.out.println("\n1. Market  2. Buy  3. Sell  4. Portfolio  5. Next market day  6. History  7. Exit");
            String c=sc.nextLine().trim(); if(c.equals("7"))break;
            if(c.equals("1")){for(Stock s:stocks)System.out.println(s.symbol+" "+money(s.price));}
            else if(c.equals("2")||c.equals("3")){
                System.out.print("Symbol: ");String symbol=sc.nextLine().trim().toUpperCase(Locale.ROOT);Stock selected=null;
                for(Stock s:stocks)if(s.symbol.equals(symbol))selected=s;
                if(selected==null){System.out.println("Unknown stock.");continue;}
                System.out.print("Quantity: ");int q;try{q=Integer.parseInt(sc.nextLine());if(q<=0)throw new NumberFormatException();}catch(NumberFormatException e){System.out.println("Invalid quantity.");continue;}
                long cost;try{cost=Math.multiplyExact(selected.price,q);}catch(ArithmeticException e){System.out.println("Order too large.");continue;}
                int held=user.holdings.getOrDefault(symbol,0);
                if(c.equals("2")){if(cost>user.cash||q>Integer.MAX_VALUE-held){System.out.println("Insufficient funds or quantity limit.");continue;}user.cash-=cost;user.holdings.put(symbol,held+q);}
                else {if(q>held){System.out.println("Insufficient shares.");continue;}user.cash+=cost;user.holdings.put(symbol,held-q);}
                user.history.add(new Transaction(c.equals("2")?"BUY":"SELL",symbol,q,selected.price));System.out.println("Trade completed.");
            } else if(c.equals("4")){long total=user.cash;for(Stock s:stocks){int q=user.holdings.getOrDefault(s.symbol,0);long value=q*s.price;total+=value;System.out.println(s.symbol+": "+q+" shares, "+money(value));}System.out.println("Cash: "+money(user.cash)+" | Equity: "+money(total)+" | Gain/loss: "+money(total-10000000));}
            else if(c.equals("5")){for(Stock s:stocks)s.price=Math.max(1,Math.min(1000000000L,Math.round(s.price*(0.95+random.nextDouble()*0.10))));System.out.println("Simulated prices updated.");}
            else if(c.equals("6")){for(Transaction t:user.history)System.out.println(t);}
            else System.out.println("Invalid choice.");
        }
    }
}
