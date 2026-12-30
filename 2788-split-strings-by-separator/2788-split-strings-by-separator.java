import java.util.regex.Pattern;
class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        String regex = Pattern.quote(String.valueOf(separator));
        List<String> list=new ArrayList<>();
        for (var i:words){
            for (var j:i.split(regex)){
                if(!j.isEmpty())list.add(j);
            }
        }
       return list;
    }
}