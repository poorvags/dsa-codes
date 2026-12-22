class ValidAnagramUnOptimized {
    public boolean isAnagram(String s, String t) {
        ArrayList<Character> arr = new ArrayList<>();
        for (char ch : s.toCharArray()){
            arr.add(ch);
        }
        for (char ch : t.toCharArray()){
            if (arr.contains(ch)){
                arr.remove(Character.valueOf(ch));
            }
            else{
                return false;
            }
        }
        return arr.isEmpty();
        
    }
}
