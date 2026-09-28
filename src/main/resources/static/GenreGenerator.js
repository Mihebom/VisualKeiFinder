//Quick way to add new genres to homepage

//["Title Card", "Val used in api call"]

const genres = new Map([["Visual Kei","(visual AND kei)"],
    ["Alternative Rock","(Alternative AND Rock)"],
    ["Pop Rock","(Pop AND Rock)"],
    ["Black Metal","(Black AND Metal)"],
    ["Metalcore","(Metalcore)"],
    ["Rock","(rock)"],
    ["Shoegaze","(shoegaze)"],
    ["Jazz","(jazz)"],
    ["Punk","(punk)"],
    ["Progressive","(progressive)"],
    ["Heavy Metal","(Heavy AND Metal)"],
    ]
    );

//["Title Card", "Val used in api call"]
const subgenres = new Map([["Okeshou Kei", "(okeshou AND kei)"],
        ["Kurofuku Kei", "(kurofuku AND kei)"],
        ["Nagoya Kei", "(nagoya AND kei)"],
        ["Shiro Kei", "(shiro AND kei)"],
        ["Soft Visual", "(soft AND visual)"],
        ["Kote Kei", "(kote AND kei)"],
        ["Tanbi Kei", "(tanbi AND kei)"],
        ["Misshitsu Kei", "(misshitsu AND kei)"],
        ["Cosplay Kei", "(cosplay AND kei)"],
        ["Wafuu Kei", "(wafuu AND kei)"],
        ["Shironuri Kei", "(shironuri AND kei)"],
        ["Pikopiko Kei", "(pikopiko AND kei)"],
        ["Iryou Kei", "(iryou AND kei)"],
        ["Osare Kei", "(osare AND kei)"],
        ["Showa Kayou Kei", "(showa AND kayou AND kei)"],
        ["Loud Kei", "(loud AND kei)"],
        ["Koteosa", "(koteosa)"],
        ["Art Kei", "(art AND kei)"],
        ["KiraKira Kei", "(kirakira AND kei)"],
        ["Menhera Kei", "(menhera AND kei)"]
    ]
);

const genreContainer = document.querySelector("div[id='genre-container']");
const subgenreContainer = document.querySelector("div[id='subgenre-container']");

genres.forEach(function (key, value) {

    genreContainer.innerHTML += "<div class='col-sm-3 item' id='" + value + "'>\n" +
        "                <div class=\"card shadow-sm\">\n" +
        "                    <a href='/v1/search/result?genre=" + key + "&page=1'>" +
        "\n" +
        "                        <img class=\"card-img-top\"\n" +
        "                             src=\"https://lastfm.freetls.fastly.net/i/u/174s/2a96cbd8b46e442fc41c2b86b821562f.png\"\n" +
        "                             alt=\"\"/>\n" +
        "\n" +
        "                    </a>\n" +
        "                    <div class=\"card-body text-center\"><p class=\"card-text text fs-4 fw-normal\">" + value + "</p>\n" +
        "                    </div>\n" +
        "                </div>\n" +
        "            </div>"

})

subgenres.forEach(function(key,value){

    subgenreContainer.innerHTML += "<div class='col-sm-3 item' id='" + value + "'>\n" +
        "                <div class=\"card shadow-sm\">\n" +
        "                    <a href='/v1/search/result?genre=" + key + "&page=1'>" +
        "\n" +
        "                        <img class=\"card-img-top\"\n" +
        "                             src=\"https://lastfm.freetls.fastly.net/i/u/174s/2a96cbd8b46e442fc41c2b86b821562f.png\"\n" +
        "                             alt=\"\"/>\n" +
        "\n" +
        "                    </a>\n" +
        "                    <div class=\"card-body text-center\"><p class=\"card-text text fs-4 fw-normal\">" + value + "</p>\n" +
        "                    </div>\n" +
        "                </div>\n" +
        "            </div>"
})



// <div class="col item">
//     <div class="card shadow-sm">
//     <svg aria-label="Placeholder: Thumbnail" class="bd-placeholder-img card-img-top" height="225"
// preserveAspectRatio="xMidYMid slice" role="img" width="100%"
// xmlns="http://www.w3.org/2000/svg">
//     <title>Placeholder</title>
// <a th:href="@{/v1/search/result(genre='(death AND metal)',page=1)}">
//     <rect width="100%" height="100%" fill="#55595c"></rect>
//     <text x="50%" y="50%" fill="#eceeef" dy=".3em">Temp</text>
// </a>
// </svg>
// <div class="card-body"><p class="card-text text">Death Metal</p>
// </div>
// </div>
// </div>
//
// "  <div class=\"col item\">\n" +
// "                <div class=\"card shadow-sm\">\n" +
// "                    <svg aria-label=\"Placeholder: Thumbnail\" class=\"bd-placeholder-img card-img-top\" height=\"225\"\n" +
// "                         preserveAspectRatio=\"xMidYMid slice\" role=\"img\" width=\"100%\"\n" +
// "                         xmlns=\"http://www.w3.org/2000/svg\">\n" +
// "                        <title>Placeholder</title>\n" +
// "                        <a href=\"/v1/search/result?genre=" + key+ "&page=1\">\n" +
// "                            <rect width=\"100%\" height=\"100%\" fill=\"#55595c\"></rect>\n" +
// "                            <text x=\"50%\" y=\"50%\" fill=\"#eceeef\" dy=\".3em\">Temp</text>\n" +
// "                        </a>\n" +
// "                    </svg>\n" +
// "                    <div class=\"card-body\"><p class=\"card-text text\">" + value + "</p>\n" +
// "                    </div>\n" +
// "                </div>\n" +
// "            </div>"

// <div class="col">
//     <div class="card text-center shadow-sm">
//     <form action="/v1/search/result" method="post">
//     <input id="genre" name="genre" value="(visual AND kei)" type="hidden"/>
//     <input id="page" name="page" value="1" type="hidden"/>
//     <input class="card-img" type="image"  src="https://lastfm.freetls.fastly.net/i/u/174s/2a96cbd8b46e442fc41c2b86b821562f.png" alt="submit"/>
//     </form>
// <div class="card-body justify-content-center">
//     <h3 class="card-text"> Visual Kei </h3>
// </div>
// </div>
// </div>

// "<div id='" + value + "' class='col item'>\n" +
// "                <div class=\"card shadow-sm\">\n" +
// "                    <svg aria-label=\"Placeholder: Thumbnail\" class=\"bd-placeholder-img card-img-top\" height=\"225\"\n" +
// "                         preserveAspectRatio=\"xMidYMid slice\" role=\"img\" width=\"100%\"\n" +
// "                         xmlns=\"http://www.w3.org/2000/svg\">\n" +
// "                        <title>Placeholder</title>\n" +
// "                        <a href=\"/v1/search/result?genre=" + key+ "&page=1\">\n" +
// "                            <rect width=\"100%\" height=\"100%\" fill=\"#55595c\"></rect>\n" +
// "                            <text x=\"50%\" y=\"50%\" fill=\"#eceeef\" dy=\".3em\">Temp</text>\n" +
// "                        </a>\n" +
// "                    </svg>\n" +
// "                    <div class=\"card-body\"><p class=\"card-text text\">" + value + "</p>\n" +
// "                    </div>\n" +
// "                </div>\n" +
// "            </div>"