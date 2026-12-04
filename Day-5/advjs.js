// map


// Map(callback) 

// callback(currentvalue ,index,arr)


let arr=[2,4,5,7] 

// arr.map((currentvalue,index,array)=>{
//     console.log(currentvalue);
//     console.log(index);
//     console.log(array);

// })


let filteredArr= arr.filter((currentvalue,index,array)=>currentvalue%2===0
    // console.log(currentvalue);
    // console.log(index);
    // console.log(array);
    
)
console.log(filteredArr)





//reduce 

// reduce(callback)

//useCallback(acc,curr,index,arr)

let sum=0;
for (let i=0;i<arr.length;i++){
    sum=sum+arr[i]
}


let  sum1=  arr.reduce((prev,curr,index,arr)=>prev+curr)
console.log(sum1) 