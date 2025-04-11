// console.log("First");
// console.log("second");
// console.log("Third");


// setTimeout(syntax)-setTimeout(function,delay)
// console.log("First");

// setTimeout(()=> console.log("second"),2000);

// console.log("Third");



// promises(three states-fullfilled,pending,rejected)

// const mypromise=new Promise((resolve,reject)=>{
//     const error=false;

//     if(!error){
//         resolve("promise resolved");
//     }
//     else{
//         reject("promise rejected");
//     }
// });

// console.log(mypromise);

// const mynextpromise=new Promise((resolve,reject)=>{
//     setTimeout(function(){
//         resolve("Mynext promise resolved")
//     },3000);
// })

// mynextpromise
//     .then((value)=>{
// console.log(value);
// })
// .catch((err)=>{
//     console.log(err);
// });

// mypromise
//     .then((value)=>
//     {
//         console.log(value)
//     }
//     )

// pending

// const fetching = fetch("https://jsonplaceholder.typicode.com/users").then(response =>{
//     return response.json();
// }).then(users =>{
//     users.forEach(users => {
//         {console.log(users)};
//     });
// })

// console.log(fetching);

// async and await

const dataobj={
    datalist:[]
}
const users= async()=>{
    const fetching = await fetch("https://jsonplaceholder.typicode.com/users")
    const userdata= await fetching.json();
   another(userdata);
    return userdata;
}

const another=(data)=>{
    dataobj.datalist=data;
console.log(dataobj);
return data;
}
console.log(dataobj);
users();
