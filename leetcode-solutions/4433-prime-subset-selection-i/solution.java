class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> list=new ArrayList<>();
        boolean[] prime= new boolean[n+1];
        Arrays.fill(prime,true);
        prime[0]=prime[1]=false;

        for(int i=2;(long)i*i<=n;i++){
            if(prime[i]){
                for(int j=i*i;j<=n;j+=i){
                    prime[j]=false;
                }
            }
        }
        long sum=0;
        for(int i=2;i<=n;i++){
            if(prime[i]){
                if(sum+i>s){
                    break;
                }
                list.add(i);
                sum+=i;
            }
           
        }
     
        return list;
    }
   
    }

