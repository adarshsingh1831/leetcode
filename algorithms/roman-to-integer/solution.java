class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int i=0;
        int j=i+1;
        int temp=0;
        for (i=0,j=i+1;j<=s.length()-1;){
            if(s.charAt(i)=='C' && s.charAt(j)=='M'){
                temp+=900;
                i+=2;
                j+=2;
            }
            else if(s.charAt(i)=='C' && s.charAt(j)=='D'){
                temp+=400;
                i+=2;
                j+=2;
            }
            else if(s.charAt(i)=='X' && s.charAt(j)=='C'){
                temp+=90;
                i+=2;
                j+=2;
            }
            else if(s.charAt(i)=='X' && s.charAt(j)=='L'){
                temp+=40;
                i+=2;
                j+=2;
            }
            else if(s.charAt(i)=='I' && s.charAt(j)=='X'){
                temp+=9;
                i+=2;
                j+=2;
            }
            else if(s.charAt(i)=='I' && s.charAt(j)=='V'){
                temp+=4;
                i+=2;
                j+=2;
            }
            else{
                temp+=map.get(s.charAt(i));
                i++;
                j++;
                
            }
            
            }
            if(i<s.length()){
                temp+=map.get(s.charAt(i));
        }
        return temp;




        
    }
}