let clickedTrack = "";

let genreTitle = "";

//To execute on release Pages only
if(window.location.href.includes("release")) {

    let tracks = document.getElementById('track-container').getElementsByTagName("div")

    if(localStorage.getItem("clickedTrack") !== null){

        clickedTrack = localStorage.getItem("clickedTrack");

        for(let track of tracks){

            if(track.getAttribute("id").toLocaleLowerCase().includes(clickedTrack.toLocaleLowerCase())){

                track.animate([

                        {
                            opacity: 0,
                            backgroundColor: "AliceBlue",
                        },
                        {
                            opacity: 1,
                            backgroundColor: "AliceBlue"
                        }

                    ], {
                        duration: 1000

                    }
                )
                document.getElementById(track.getAttribute("id")).scrollIntoView();

                localStorage.removeItem("clickedTrack");

            }

        }
    }

}


//To execute on Search Pages only
if(window.location.pathname.includes("search")){

    if(localStorage.getItem("genreTitle") !== null){
        genreTitle = localStorage.getItem("genreTitle");
    }

    //Set title to genre name
    document.getElementById("title").innerText = genreTitle;

    //Set header to display top artist in {genre}
    document.getElementById("header").innerText = "Top Artists in " + genreTitle;
}





console.log(localStorage.getItem("clickedTrack"))
console.log(localStorage.getItem("genreTitle"));

