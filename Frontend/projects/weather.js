const apiKey = "441060cdd68249f99a750345250301";

const getweather = document
  .getElementById("getweather")
  .addEventListener("click", function () {
    const cityname = document.getElementById("cityname");
    const city = cityname.value.trim();
    const weatherresult = document.getElementById("weatherresult");
    const errormessage = document.getElementById("errormessage");
    console.log(city);
    if (!city) {
      errormessage.textContent = "Enter a Valid Cityname!!!";
      weatherresult.classList.add("hidden");
      return;
    }
    fetch(
     `https://api.weatherapi.com/v1/current.json?key=${apiKey}&q=${city}`
    )
      .then((response) => {
        console.log(response);
        if (!response) {
          throw new Error("city not found!!!");
        }
        return response.json();
      })
      .then((data) => {
        const { name, main, weather } = data;
        document.getElementById("cityname").textContent = `weather in ${name}`;
        document.getElementById(
          "temperature").textContent = `Temperature is ${main.temp}°C feels like ${main.feels_like}`;
        document.getElementById(
          "description"
        ).textContent = `condition:${weather[0].description}`;

        errormessage.textContent = "";
        weatherresult.classList.remove("hidden");
      });
  });
