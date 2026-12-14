class Solution {
    public String sortSentence(String s) {

    String[] str = s.split(" ");
    String[] temp = new String[str.length];

    for (String elem : str) {
        int i = elem.charAt(elem.length() - 1) - '0';

        temp[i - 1] = elem.substring(0, elem.length() - 1);
    }

    String Sen = String.join(" ", temp);

    return Sen;
}

}