public class CPalindromo {
    private String s;
    private boolean p = true;
    public void SetS(String s) {
        this.s = s;
    }
    public void Palindromo() {
        String s2 = "";
        s = s.toUpperCase();
        for (int i = 0; i < s.length(); i++) {
            if (this.s.charAt(i) != ' ') {
                s2 += this.s.charAt(i);
            }
        }
        for (int i = 0, j = s2.length() - 1; i < j; i++, j--) {
            if (s2.charAt(i) != s2.charAt(j)) {p = false;
                break;
            }
        }
    }
    public boolean getP() {
        return p;
    }
}