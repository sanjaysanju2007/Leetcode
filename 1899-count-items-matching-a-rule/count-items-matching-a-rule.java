class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int s=0;
        for(int i=0;i<items.size();i++){
            if(ruleKey.equals("type") && items.get(i).get(0).equals(ruleValue)) s++;
            if(ruleKey.equals("color") && items.get(i).get(1).equals(ruleValue)) s++;
            if(ruleKey.equals("name") && items.get(i).get(2).equals(ruleValue)) s++;
        }
        return s;
    }
}