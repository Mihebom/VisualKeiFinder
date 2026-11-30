<h1>Visual-Kei Finder</h1>

<h2>Description</h2>
<br> A website that allows a user to search for Visual-Kei artists by genre or directly by name, returning information related to the band or artist such as albums, streaming links or similar bands/artists <br />

## Build & Run

Just visit the website below, as this website is hosted on a free server it will take around 60 seconds to load:

https://visual-beta-latest.onrender.com/

MusicBrainz has a strict rate limit on requests, so in some cases it is necessary to wait a couple of seconds before reloading a page if a rate limit error shows.

## Architecture

- **Spring Boot**: Client requests and concurrency was handled using Spring Boot.
- **Thymeleaf**: The HTML pages on this website were generated with Thymleaf.
- **MusicBrainz API**: The search function and the ability to search for artists by genre was sourced from the MusicBrainz API and, to retrieve general information such as albums and singles
- **Deezer API**: Snippets from the various artists' releases were sourced from the Deezer API
- **LastFM API**: Information such as album covers and similar artists was sourced from the LastFM API

## Roadmap / Ideas

- [ ] Improve server efficiency
- [ ] Improve response times
- [ ] Add user accounts 
- [ ] Add a feature to save favourite artists
- [ ] Implement a social aspect by allowing users to leave comments on albums, singles and artists


<!--
 ```diff
- text in red
+ text in green
! text in orange
# text in gray
@@ text in purple (and bold)@@
```
--!>
