function trafficlight(colour){
    if(colour=="red"){
        console.log("Stop");
    }

    else if(colour=="yellow"){
        console.log("slow down");
    }

    else{
        console.log("Go");
    }

}

let a=prompt("Enter the colour:");
console.log(a);
let b;
b=a.toLowerCase();
trafficlight(b);