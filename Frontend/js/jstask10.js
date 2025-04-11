function sumofarray(a){
    var sum=0;
    // for(var i=0;i<a.length;i++)
    // for(var i in a)
    for( var i of a)
    {
        // sum=sum+a[i];
        sum=sum+i;
    }
    return sum;
}

const a=[10,20,30,40,50];
console.log(a);
console.log(sumofarray(a));