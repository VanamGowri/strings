class Main {
    public static void main(String[] args) {
        String s="Java programming language";
        String words[]=s.split(" ");

        String largest="";
        for(String w:words){
            if(w.length()>largest.length())
                largest=w;
        }

        System.out.println(largest);
    }
}