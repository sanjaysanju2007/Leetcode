class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> vid=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(!vid.contains(bulbs.get(i))){
                vid.add(bulbs.get(i));
            }else{
                vid.remove(bulbs.get(i));
            }
        }
        Collections.sort(vid);
        return vid;
    }
}