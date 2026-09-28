//
// First Failed Attempt :C
//
// document.addEventListener("DOMContentLoaded", () => {
//
//     const container = document.getElementById("pageNumContainer");
//
//     const queryString = window.location.search;
//
//     const queryParams = new URLSearchParams(queryString);
//
//     const genre = queryParams.get("genre");
//
//
//     var currentSet = 0;
//
//     var currentMax = 10;
//
//     let test = 0;
//
//     var currentPage = Number(queryParams.get("page"));
//
//     var pageNumber = 0;
//
//     var urlString = "";
//
//
//     if(localStorage.getItem("current")){
//         currentSet = Number(localStorage.getItem("current"));
//     } else {
//         localStorage.setItem("current", (0).toString());
//         currentSet = Number(localStorage.getItem("current"));
//     }
//
//     if(localStorage.getItem("pageNum")){
//         pageNumber = Number(localStorage.getItem("pageNum"));
//     } else {
//         localStorage.setItem("pageNum", container.getAttribute("value"));
//
//     }
//     if(localStorage.getItem("cMax")){
//         currentMax = Number(localStorage.getItem("cMax"));
//     } else {
//         localStorage.setItem("cMax", (10).toString());
//     }
//
//     //Previous Button Logic
//     previousOnClick();
//
//     //If page number is under 10 just show all possible pages as it's within the limit
//     if(pageNumber < 10){
//
//         for (let i = 0; i < pageNumber; i++) {
//
//             //check if genre is null or not as this changes what endpoint to redirect to
//             if(genre === null) {
//                 urlString = decodeURI("/v1/search/result?page=" + (i + 1));
//
//             } else {
//                 urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (i + 1));
//             }
//
//             //for each iteration add a list element to the container for each available page number
//             container.innerHTML += `<li class="page-item" ><a class="page-link" id=${i + 1} class="page-link" href="">${i + 1}</a></li>`;
//             const hrefAttr = document.getElementById((i+1).toString())
//             hrefAttr.setAttribute("href", urlString)
//
//         }
//     } else {
//
//         console.log(currentMax)
//         console.log(pageNumber)
//         console.log(currentSet)
//
//
//
//
//
//         if(currentPage > (currentSet + 10)) {
//
//             pageNumber -= 10;
//             currentSet += 10;
//
//             localStorage.setItem("pageNum",(pageNumber).toString());
//             localStorage.setItem("current",(currentSet).toString());
//
//             if(10 % pageNumber === 10){
//                 currentMax += 10;
//                 localStorage.setItem("cMax",currentMax.toString())
//
//             } else {
//                 currentMax -= pageNumber;
//                 localStorage.setItem("cMax",currentMax.toString())
//             }
//
//
//             doThis(currentMax);
//
//         } else {
//             //when it no longer == 10 then just print the rest
//             doThis(currentMax);
//         }
//
//
//     }
//
//
//
//     //Next Button Logic
//     nextOnClick();
//
//
//
//         function doThis(counter){
//
//
//             container.innerHTML = "";
//
//             //first clear container to ensure only next 10 elements are shown
//
//
//
//             //messy but show only 10 page redirects per page, once next is selected show another ten
//             //to prevent exceptions there is a check that I (set of pages) is within the range of the maximum number of pages and I + 10 to ensure that only 10 page redirects are shown per page
//             for (let i = currentSet; i < counter; i++) {
//
//                 if(genre === null) {
//                     urlString = decodeURI("/v1/search/result?page=" + (i + 1));
//
//                 } else {
//                     urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (i + 1));
//                 }
//
//                 //for each iteration add a list element to the container for each available page number
//                 //later if the page number exceeds 10 then make the next button active
//                 container.innerHTML += `<li class="page-item"  ><a class="page-link" id=${i + 1} class="page-link" href="">${i + 1}</a></li>`;
//                 const hrefAttr = document.getElementById((i + 1).toString())
//                 hrefAttr.setAttribute("href", urlString)
//
//
//             }
//         }
//
//     function previousOnClick(){
//
//         container.innerHTML += "<li class='page-item'><a class='page-link' id='prev' href=''>Previous</a></li>"
//
//         if(currentPage === "1"){
//
//             const prev = document.getElementById("prev");
//             prev.parentElement.setAttribute("class","page-item disabled")
//
//         } else {
//
//             if(genre === null) {
//                 urlString = decodeURI("/v1/search/result?page=" + (Number(currentPage) - 1));
//
//             } else {
//                 urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (Number(currentPage) - 1));
//             }
//
//             const previousBtn = document.getElementById("prev");
//             previousBtn.parentElement.setAttribute("class","page-item");
//             previousBtn.setAttribute("href", urlString);
//         }
//
//
//
//     }
//
//     function nextOnClick(){
//
//         container.innerHTML +="<li class='page-item'><a class='page-link' href='' id='nxt'>Next</a></li>"
//
//         const nextBtn = document.getElementById("nxt");
//
//         nextBtn.addEventListener("click", () => {
//
//             if(genre === null) {
//                 urlString = decodeURI("/v1/search/result?page=" + (currentPage += 1));
//
//             } else {
//                 urlString = decodeURI("/v1/search/result?genre=" + genre + "&page=" + (currentPage += 1));
//             }
//
//             nextBtn.setAttribute("href", urlString);
//
//         });
//
//
//
//     }
//
//     //activePageCheck(currentPage);
//
// })
//
//
// //sign posting logic for active page
// //find the tag which id matches the current page number
// //get the tags parent node (li element) and set its class to active to use bootstraps styling for an active page
// function activePageCheck(pageNum){
//     //to use variable within query selector use CSS.escape link shown below to ensure variable is properly added to expression
//     const linkTag = document.querySelector("a[id=" + CSS.escape(pageNum) + "]")
//
//     linkTag.parentElement.setAttribute("class", "page-item active");
// }