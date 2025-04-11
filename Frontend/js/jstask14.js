
let   istoggle=true;
function togglepara(){
    const paragraph=document.getElementById("myparagraph");
    const button=document.getElementById("togglebutton");
    
    if(istoggle){
        paragraph.style.display="block";
        //button.style.display="none";
    
        button.style.position="absolute";
        button.style.top="70%";
        button.style.left="35%";
    
        console.log("para toggled"); 
    }
    // istoggle = !istoggle;
    else{

    paragraph.style.display="none";
    button.style.position="absolute";
    button.style.top="50%";
    button.style.left="35%";

    console.log("para default"); 
    }

    istoggle = !istoggle;
}

