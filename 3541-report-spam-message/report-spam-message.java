class Solution {
    public boolean reportSpam(String[] message, String[] bannedWords) {
        HashSet<String> set=new HashSet<>(Arrays.asList(bannedWords));
        int c=0;
        for( String s: message){
            if(set.contains(s)){
                c++;
            }
        }
        return (c>=2)? true:false;
    }
}