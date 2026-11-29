class Pair {
    String word;
    int level;

    Pair(String word, int level) {
        this.word = word;
        this.level = level;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for(int i=0;i<wordList.size();i++) set.add(wordList.get(i));
        if(!set.contains(endWord)) return 0;
        set.remove(beginWord);
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(beginWord,1));
        while(!q.isEmpty()){
            String word = q.peek().word;
            int l = q.peek().level;
            q.remove();
            if(word.equals(endWord)) return l;
            for(int i=0;i<word.length();i++){
                for(char ch = 'a' ; ch <= 'z' ; ch++){
                    char[] arr = word.toCharArray();
                    arr[i] = ch;
                    String s = new String(arr);
                    if(set.contains(s)) {
                        q.offer(new Pair(s,l+1));
                        set.remove(s);
                    }
                }
            }
        }
        return 0;
    }
}