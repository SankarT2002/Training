function duplicateelements(arr){
    for(var i=0;i<arr.length;i++){
        for(var j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                arr.splice(j,1);
                j--;
            }
        }
    }
    return arr;
}

var a=[1,1,2,2,2,3,4,5,5];
console.log("Array = [" + duplicateelements(a) + "]");
