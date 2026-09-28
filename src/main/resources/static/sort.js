//Get Dropdown box
const filterOps = document.getElementById("filter");

//Get List Container
const container = document.getElementById("result-container");

//for Relevance
const relSort = Array.from(container.getElementsByClassName("item"));

//Get all input elements with the attribute name releaseDate
//Convention == 'ElementName[name="AttributeName/Value"]'
const releaseDates = Array.from(document.querySelectorAll('input[name="releaseDate"]'));

//add a listener for the change in selected value
filterOps.addEventListener("change", function () {


    if(this.value === "rel") {

        //clear container
        container.innerHTML = "";

        //add each item box in array and add it back into the container
        relSort.forEach(item => container.appendChild(item));

    } else if (this.value === "az"){

        //extract artists elements from artist container
        const azSort = Array.from(container.getElementsByClassName("item"));


        //sort list in ascending order
        azSort.sort((a, b) =>
            a.querySelector("p.text").textContent.localeCompare(b.querySelector("p.text").textContent)
        );

        //clear container
        container.innerHTML = "";

        azSort.forEach(item => console.log(item))

        //append artists in array to artist container
        azSort.forEach(item => container.appendChild(item));




    } else if (this.value === "za"){

        //extract artists elements from artist container
        const zaSort = Array.from(container.getElementsByClassName("item"));

        //sort list in descending order
        zaSort.sort((a, b) => b.querySelector("p.text").textContent.localeCompare(a.querySelector("p.text").textContent));

        //clear container
        container.innerHTML = "";

        //append artists in array to artist container
        zaSort.forEach(item => container.appendChild(item));

    } else if (this.value === "new"){

        const newSort = Array.from(container.getElementsByClassName("item"));

        newSort.sort((a, b) => {


            //a.querySelector("input[name='releaseDate']").getAttribute("value").localeCompare(b.querySelector("input[name='releaseDate']").getAttribute("value"));

            //document.querySelectorAll("input[name='releaseDate']");
            return b.querySelector("input[name='releaseDate']").getAttribute("value").localeCompare(a.querySelector("input[name='releaseDate']").getAttribute("value"));

            //return b.getElementsByTagName("input")[2].getAttribute("value").localeCompare(a.getElementsByTagName("input")[2].getAttribute("value"));
        })

        container.innerHTML = "";

        newSort.forEach(item => container.appendChild(item));


    } else if (this.value === "old"){

        const oldSort = Array.from(container.getElementsByClassName("item"));

        oldSort.sort((a, b) => {

            return a.querySelector("input[name='releaseDate']").getAttribute("value").localeCompare(b.querySelector("input[name='releaseDate']").getAttribute("value"));
        })

        container.innerHTML = "";

        oldSort.forEach(item => container.appendChild(item));

    }

    //get all li elements

    //get date data from each element

    //sort each element by date in asc or desc order




} )