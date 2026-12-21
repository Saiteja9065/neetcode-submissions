class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> strlist = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
            int leng = Integer.parseInt(str.substring(i,j));
            i = j+1;
            strlist.add(str.substring(i,i+leng));
            i+=leng;
        }
        return strlist;

    }
}
