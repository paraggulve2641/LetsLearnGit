class Stock{
    public static void main(String[] args){
       int arr[]={10,20,30,40,43,32};
       int maxProfit = 0;
       int buy = Integer.MAX_VALUE;
       for(int i :arr){
        if(i<buy){
            buy = i;
        }
        else{
            maxProfit = Math.max(i-buy,maxProfit);
        }
       }
       System.out.println(maxProfit);
    }
}