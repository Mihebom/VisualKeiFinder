
if(window.location.href.includes("artist")) {
    let tracks = document.getElementById("top-track-container").getElementsByTagName("a");

    for (let track of tracks) {

        track.addEventListener("click", (e) => {

            localStorage.setItem("clickedTrack", track.getAttribute("id"))
        })

    }
} else if(window.location.pathname.includes("/")) {
    let genres = document.getElementById("genre-containers").getElementsByClassName("col-sm-3 item");

    console.log("test")
    for (let genre of genres) {

        genre.addEventListener("click", (e) => {
            localStorage.setItem("genreTitle", genre.getAttribute("id"));
        })

    }
}
