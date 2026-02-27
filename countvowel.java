class Main {
    public static void main(String[] args) {
        String s = "education";
        int v=0, c=0;

        for(char ch : s.toCharArray()){
            if("aeiouAEIOU".indexOf(ch)!=-1)
                v++;
            else if(Character.isLetter(ch))
                c++;
        }

        System.out.println("Vowels="+v);
        System.out.println("Consonants="+c);
    }
}