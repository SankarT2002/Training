
function countvowels(str){
var c;
var vowels=0;
for(var i=0;i<str.length;i++){
    c=str.charAt(i);
    if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
        vowels=vowels+1;
    }
}
return vowels;
}

let s;
s=prompt("Enter string:");
let s1=s.toLowerCase();
console.log("Original String: "+s);
console.log("Lowercased String "+s1);
console.log("Number of vowels: " + countvowels(s1));