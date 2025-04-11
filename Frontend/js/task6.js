function citizen(a){
    a=Number(a);
    if(a<18){
        console.log("Minor Citizen")
    }
    else if(a>=18 && a<65){
        console.log(" Adult Citizen")
    }
    else{
        console.log("Senior citizen")
    }
}

var age=prompt("Enter the age:");
citizen(age);