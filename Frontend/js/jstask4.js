function pricesum(arr){
    var sum=0;
for(var i=0;i<arr.length;i++){
    sum=sum+arr[i];
}
return sum;
}

let a=[100.5,200,80,60,36];
console.log("Total price: "+ pricesum(a));