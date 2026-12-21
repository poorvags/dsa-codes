public boolean ValidPalindrome(String s) {
    if (s.isEmpty()){
        return true;
    }
    String x = s.toLowerCase().replaceAll(" ","").replaceAll("[^a-zA-Z0-9]", "");
    int left = 0;
    int right = x.length() - 1;

    while (right > left){
        if (x.charAt(left) != x.charAt(right) ){
            return false;
        }
        left++;
        right--;
    }
    return true;
}
    void main() {
        System.out.println(ValidPalindrome("A man, a plan, a canal: Panama"));
    }
