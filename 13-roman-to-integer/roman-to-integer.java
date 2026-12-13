class Solution {
    static HashMap<String,Integer> values =new HashMap<>();
static{
values.put("I",1);
values.put("V",5);
values.put("X",10);
values.put("L",50);
values.put("C",100);
values.put("D",500);
values.put("M",1000);
// values.put("IV",4);
// values.put("IX",9);
// values.put("XL",40);
// values.put("XC",90);
// values.put("CD",400);
// values.put("CM",900);
}


    public int romanToInt(String s) {
        int n=s.length();
        int sum=0;
        for(int i=0;i<n;i++){
        int cur=values.get(String.valueOf(s.charAt(i)));
        int next=(i+1<n)?values.get(String.valueOf(s.charAt(i+1))):0;
            if(cur<next){
             sum-=cur;
            }else{
                sum+=cur;
            }
        
        }
        return sum;
    }
}