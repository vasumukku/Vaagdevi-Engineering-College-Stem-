// let obj = new Promise((resolve, reject) => {
//     resolve("done")
// })

// .then(() => {console.log("successs")})
// .catch((failed) => {console.log("failedd...", failed)});






async function deliverPizza() {
    let pizza = new Promise((resolve, reject) => {

        let pizzaReady = true;

        if (pizzaReady) {
            resolve("Pizza Delivered 🍕");
        } else {
            reject("Pizza Not Delivered 😔");
        }

    });

    try {
        let message = await pizza;
        console.log(message);
    } catch (message) {
        console.log(message);
    }
}

deliverPizza();


fetch("https://jsonplaceholder.typicode.com/todos/1")
.then((response) => response.json())
.then((data) => {
    console.log("Data Received:");
    console.log(data);
})
.catch((error) => {
    console.log("Error:", error);
});