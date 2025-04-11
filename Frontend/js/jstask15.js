const parent=document.querySelector(".parent");
const child=document.querySelector(".child");

child.addEventListener('click',function() {
// parent.style.backgroundColor="red";

const color=window.getComputedStyle(parent).backgroundColor;

if(color==="rgb(255, 0, 0)"){
    parent.style.backgroundColor="black";
}
else{
    parent.style.backgroundColor="red";
}
console.log("background color changed");
});