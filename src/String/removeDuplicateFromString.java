package String;

public class removeDuplicateFromString {
    public   static String removeDups(String s) {

        int ans[] = new int[123];

        char ch[] = s.toCharArray();
        int n = ch.length;
        for(int i=0; i<n; i++){
            ans[ch[i]]++;
        }

        String str ="";

        for(int i =0; i<n; i++){
            if(ans[ch[i]]==1){
                str=str+ch[i];
            }
            else if(ans[ch[i]]>=2){
                str=str+ch[i];
                ans[ch[i]]=0;
            }
        }
        return str;
    }
    public static void main(String[] args) {

        String s =  "zvvo";
        System.out.println(removeDups(s));
        System.out.println((int) 'z');
    }
}
