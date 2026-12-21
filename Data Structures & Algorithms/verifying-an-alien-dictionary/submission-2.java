class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character, Integer> map = new HashMap<>();

        for ( int i = 0 ; i < order.length() ; i++){
            map.put(order.charAt(i),i);
        }


        for ( int i = 1 ; i < words.length ; i++){
            int k = words[i-1].length() ;
            int l = words[i].length() ;
            int j=0 ; 



            while (k>j){

                if (j==k || j==l){
                    if (k<l){
                        break ;
                    }
                    else{
                        return false ;
                    }
                }
                int left = map.get(words[i-1].charAt(j));
                int right =map.get(words[i].charAt(j));

                if (left > right ){
                    return false ;
                }
                else if (right > left){
                    break ; 
                }
                j++;
            }




        } 

        return true;
    }
}