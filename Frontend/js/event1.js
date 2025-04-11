const data={
    default:"default Lorem ipsum dolor sit amet consectetur adipisicing elit. Inventore aspernatur quis ut earum perspiciatis iste ipsa recusandae accusantium ea. Maiores necessitatibus quia optio laudantium aut incidunt. Cupiditate ex animi facilis! Possimus eius libero praesentium nisi qui cum non ratione iure voluptatibus odio totam veritatis saepe vitae, necessitatibus itaque quibusdam, provident minima dicta, perferendis mollitia in ipsa. Nam sequi vitae eligendi.Corrupti iusto quae recusandae, cum ipsum suscipit eligendi maiores repellat voluptatum cupiditate, delectus accusamus ab iure libero, quia exercitationem magni odit natus quos voluptate omnis. Vel eum eveniet at quo.Lorem ipsum dolor sit amet consectetur adipisicing elit. Inventore aspernatur quis ut earum perspiciatis iste ipsa recusandae accusantium ea. Maiores necessitatibus quia optio laudantium aut incidunt. Cupiditate ex animi facilis!",


    home:"home Lorem ipsum dolor, sit amet consectetur adipisicing elit. Doloremque eius asperiores magni ullam amet quod omnis eaque ipsum molestias hic esse, mollitia repudiandae commodi? Numquam recusandae dolorem sint ad veniam!Voluptate dicta quis corporis ipsum aliquam, fugiat perferendis! Dignissimos sequi vero nisi laboriosam distinctio debitis, provident odio exercitationem quidem excepturi illo itaque suscipit. Quos ullam qui error iusto aut quam?",


    products:"products >Product descriptions are one of the most important parts of your ecommerce site because they serve to convince potential customers to buy your product. A good product description will give customers the details they need to know what they are buying while also being well-written enough to persuade anyone on the fence about making the purchase. On top of that, you want to be mindful of using keywords properly so your products can show up in search results when people are looking for the types of products you sell. Plus, make sure you consider additional elements like product photos and videos, as well as user reviews, in addition to your written descriptions. Let's dive into some good examples to take inspiration from.",


    aboutus:"aboutus The sustainable apparel brand, PANGAIA, has a particular aesthetic.They feature lots of natural scenes with monochromatically-clad humans in them, just as we see in this above-the-fold image on their About Us page.Referring to themselves as a “materials science company”, they simply describe their mission of “bringing problem-solving innovations to the world through premium lifestyle products and experiences."
}

const home=document.querySelector("#home");
const products=document.querySelector("#products");
const about=document.querySelector("#aboutus");

home.addEventListener("mouseover",homeimage);
products.addEventListener("mouseover",productsimage);
about.addEventListener("mouseover",aboutusimage);

home.addEventListener("mouseout",back);
products.addEventListener("mouseout",back);
about.addEventListener("mouseout",back);

function homeimage(){
    document.getElementById("adimage").src="imagesjs/london.webp";
}

function productsimage(){
    document.getElementById("adimage").src="imagesjs/barcelona.avif";
}

// function productsimageb(){
//     document.getElementById("adimage").src="imagesjs/flipkart (1).webp";
// }

function aboutusimage(){
    document.getElementById("adimage").src="imagesjs/amsterdam.jpeg";
}

// function aboutusimageb(){
//     document.getElementById("adimage").src="imagesjs/flipkart (1).webp";
// }

function back(){
    document.getElementById("adimage").src="imagesjs/flipkart (1).webp";
}

// const description1=document.querySelector("#default").innerHTML;
// const homedescription=document.querySelector("#homedescription").innerHTML;
// const productsdescription=document.querySelector("#productsdescription").innerHTML;
// const aboutusdescription=document.querySelector("#aboutusdescription").innerHTML;



// home.addEventListener("click",homecontent);
// products.addEventListener("click",productscontent);
// about.addEventListener("click",aboutuscontent);
home.addEventListener("click",changecontent);
products.addEventListener("click",changecontent);
about.addEventListener("click",changecontent);

home.addEventListener("dblclick",contentback);
products.addEventListener("dblclick",contentback);
about.addEventListener("dblclick",contentback);


// function homecontent(){
//     document.getElementById("default").innerHTML=homedescription;
// }

// function productscontent(){
//     document.getElementById("default").innerHTML=productsdescription;
// }

// function aboutuscontent(){
//     document.getElementById("default").innerHTML=aboutusdescription;
// }

function changecontent(e){
    document.getElementById("default").innerHTML=data[e.target.id];
}

function contentback(){
    document.getElementById("default").innerHTML=data["default"];
}