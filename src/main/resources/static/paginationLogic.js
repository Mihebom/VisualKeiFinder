const pageCont = document.querySelector("ul[id='pageNumContainer']")
//Used to check which logic to use between the search and artist resource
const pageCheck = window.location.href;
const pageRef = window.location.search;
let pageQueries = new URLSearchParams(pageRef);
//Access the pagecounter element and extract the value
let currentPage = Number(pageQueries.get("page"));
let genre = pageQueries.get("genre");
let type = "";
let urlString = "";
let artistID = "";
let artistName = "";
const totalNumOfPages = Number(pageCont.getAttribute("value"));
const submitButton = document.getElementById("filter-submit")
const pageIndicator = document.getElementById("filter-pageOf");
const filterContainer = document.getElementById("filter-container");

//Check if the current resource is the search resource to populate the necessary values to build urlStrings
if(pageCheck.includes("release")){
    type = pageQueries.get("type");
}

//Check if the current resource is the artist resource to populate the necessary values to build urlStrings
if(pageCheck.includes("artist")){
    artistID = pageQueries.get("id");
    artistName = pageQueries.get("artist")
}

//populate the page button window based on given criteria
function pageButtons(){

    pageCont.innerHTML = "";

    //in relation to the current page what are the next set of pages that we can display
    //based on (currentPage - (pageWindow /2)
    //round down
    let maxLeft = (currentPage - Math.floor(10/2))

    //in relation to the current page what are the next set of pages that we can display
    //based on (currentPage + (pageWindow /2)
    //round down
    let maxRight = (currentPage + Math.floor(10/2))

    console.log(currentPage)


    //Makes sure maxLeft is never less than 0 to ensure that only pageNums within range are displayed
    if(maxLeft < 1){
        maxLeft = 1;
        maxRight = 10;
    }

    //Makes sure maxRight is never greater than totalNumOfPages to ensure that only pageNums within range are displayed
    if(maxRight > totalNumOfPages) {

        maxLeft = totalNumOfPages - 10
        maxRight = totalNumOfPages;

        if(maxLeft < 1){
            maxLeft = 1;
        }

    }


    firstBtn();

    //in relation to the current page, show the maxRight and maxLeft page btns possible, on screen
    for (let page = maxLeft; page <= maxRight; page++) {


        //Check which resource we are using as this affects the type of url we will be populating
        if (pageCheck.includes("search")) {
            // if (genre === null) {
            //     console.log("VISUAL KEI")
            //     pageCont.innerHTML += "<li class='page-item'>" + "<a class='page-link' id=" + page +" href='/v1/search/result?page=" + page + "'>" + page + "</a>" + "</li>";
            // } else {
                console.log(genre)
                pageCont.innerHTML += "<li class='page-item'>" + "<a class='page-link' id=" + page +" href='/v1/search/result?genre=" + genre +"&page=" + page + "'>" + page + "</a>" + "</li>";


        } else {

            pageCont.innerHTML += "<li class='page-item'>" + "<a class='page-link' id='" + page + "' href='/v1/release/result?page=" + page + "&artist=" + artistName + "&id=" + artistID + "&type="+ type +"'>" + page + " </a>" + "</li>";


        }


    }

    lastBtn()

}

//simple page checks
function activePageCheck(page){
    //to use variable within query selector use CSS.escape link shown below to ensure variable is properly added to expression
    const linkTag = document.querySelector("a[id=" + CSS.escape(page) + "]")

    linkTag.parentElement.setAttribute("class", "page-item active");

    //disables first or last button based on the current page num (e.g. if the current page is 1, disable the first button)
    if(currentPage === 1) {
        document.getElementById("fst").parentElement.setAttribute("class","page-item disabled")
    } else {
        document.getElementById("fst").parentElement.setAttribute("class","page-item")
    }

    if(currentPage === totalNumOfPages){
        document.getElementById("lst").parentElement.setAttribute("class","page-item disabled")
    } else{
        document.getElementById("lst").parentElement.setAttribute("class","page-item")
    }


    //Shows user the current page they are on
    pageIndicator.textContent = "Page " + currentPage + " of " + totalNumOfPages;

}

//input filter for quicker navigation
function pageFilter() {

    let inputVal = Number(document.getElementById("filter-search").value);

    //first check if the inputVal is valid, if not show an error message
    //otherwise send the user the page they input
    if (inputVal < 1 || inputVal > totalNumOfPages || isNaN(inputVal)) {

        if(document.getElementById("error")) {

        } else {
            const errorMsg = document.createElement("p")
            errorMsg.innerText = "Please Enter a Valid Number!"
            errorMsg.style.color = "red"
            errorMsg.id="error"
            filterContainer.appendChild(errorMsg)
        }


    } else {

        //simply take user  the page they input
        // if (genre === null) {
        //     window.location.replace(decodeURI("/v1/search/result?page=" + (inputVal)))
        //
        //     if (document.getElementById("error")) {
        //         filterContainer.lastChild.remove();
        //     }
        //
        // } else {
            window.location.replace(decodeURI("/v1/search/result?genre=" + genre + "&page=" + (inputVal)))

            if (document.getElementById("error")) {
                filterContainer.lastChild.remove();
            }
        // }
    }



}

//Quick access to first page
function firstBtn(){

    if(pageCheck.includes("search")) {
        if (genre === null) {
            urlString = decodeURI("/v1/search/result?page=" + (1));

        } else {
            urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (1));
        }

    } else {
        urlString = decodeURI("/v1/release/result?page=" + (1) + "&artist=" + (artistName) + "&id=" + (artistID) + "&type=" + (type));
    }

    //create page items with the appropriate link to page
    pageCont.innerHTML+="<li class='page-item'><a class='page-link' href='' id='fst'>First</a></li>"
    const hrefAttr = document.getElementById("fst")
    hrefAttr.setAttribute("href", urlString)

}

//Quick access to last page
function lastBtn(){

    if(pageCheck.includes("search")) {

        if (genre === null) {
            urlString = decodeURI("/v1/search/result?page=" + (totalNumOfPages));

        } else {
            urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (totalNumOfPages));
        }

    } else {
        urlString = decodeURI("/v1/release/result?page=" + (totalNumOfPages) + "&artist=" + (artistName) + "&id=" + (artistID) + "&type=" + (type));
    }

    pageCont.innerHTML+="<li class='page-item'><a class='page-link' href='' id='lst'>Last</a></li>"
    const hrefAttr = document.getElementById("lst")
    hrefAttr.setAttribute("href", urlString)

}

//event listener for filter submit button
submitButton.addEventListener("click",pageFilter)

pageButtons();

activePageCheck(currentPage);

console.log(totalNumOfPages)


