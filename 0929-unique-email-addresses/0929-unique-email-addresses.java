class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<emails.length;i++){
            String email=emails[i];

            int idx=email.indexOf('@');
            String name=email.substring(0,idx);
            String domain=email.substring(idx);

            int plus=name.indexOf('+');
            if(plus!=-1)
                name=name.substring(0,plus);
            name=name.replace(".","");
            set.add(name+domain);
             
        }
        return set.size();
        
    }
}