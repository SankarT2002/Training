function tables(n){
    for(var i=1;i<=10;i++){
        console.log(`${n} * ${i} = ${n*i}`);
    }
}

var n=Number(prompt("Enter the number: "));
tables(n);