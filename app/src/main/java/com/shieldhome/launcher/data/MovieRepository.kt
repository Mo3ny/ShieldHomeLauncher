package com.shieldhome.launcher.data

data class MediaItem(
    val id: String,
    val title: String,
    val description: String,
    val posterUrl: String,
    val bannerUrl: String,
    val category: String,
    val year: String = "",
    val rating: String = "",
    val duration: String = "",
    val studio: String = "",
    val quality: String = "4K"
)

object MovieRepository {
    fun getTrendingMovies(): List<MediaItem> {
        return listOf(
            MediaItem("1", "Inception", "A thief who steals corporate secrets through the use of dream-sharing technology.", "https://image.tmdb.org/t/p/w500/9gk7ad91unvH199j09p1Uup8P9h.jpg", "https://image.tmdb.org/t/p/original/s3T31h9vYvdfmU7tUJyHi6rYnZ2.jpg", "Trending", "2010", "8.8", "2h 28m", "Warner Bros."),
            MediaItem("2", "Interstellar", "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.", "https://image.tmdb.org/t/p/w500/gEU2QvYvT6fdDcYv9Gv79m9biC0.jpg", "https://image.tmdb.org/t/p/original/rAiT6vH7shvN06aNznmS86Gz9Rf.jpg", "Trending", "2014", "8.7", "2h 49m", "Paramount"),
            MediaItem("3", "The Dark Knight", "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham.", "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDp9QvSksvpkp7r3HME.jpg", "https://image.tmdb.org/t/p/original/dqG7BgeS9v9uF97uZ9u6P3Nrg1S.jpg", "Trending", "2008", "9.0", "2h 32m", "DC Films"),
            MediaItem("4", "The Matrix", "A computer hacker learns from mysterious rebels about the true nature of his reality.", "https://image.tmdb.org/t/p/w500/f89U3Y9S76sb97MaVFgFPTSbc97.jpg", "https://image.tmdb.org/t/p/original/7uRb07a08v0n3S80Iayf39vUInA.jpg", "Trending", "1999", "8.7", "2h 16m", "Warner Bros.")
        )
    }

    fun getPopularShows(): List<MediaItem> {
        return listOf(
            MediaItem("5", "The Last of Us", "After a global pandemic destroys civilization, a hardened survivor takes charge of a 14-year-old girl.", "https://image.tmdb.org/t/p/w500/uKVHBwwS3p51MG6ST6o19p86izq.jpg", "https://image.tmdb.org/t/p/original/uDqXsSfsUn0vD6SjT87YmCUZ9Y8.jpg", "TV Shows", "2023", "8.8", "1 Season", "HBO"),
            MediaItem("6", "Stranger Things", "When a young boy vanishes, a small town uncovers a mystery involving secret experiments.", "https://image.tmdb.org/t/p/w500/49WJfev0moxm9Zp668nqpS3STvW.jpg", "https://image.tmdb.org/t/p/original/56v2KjIuLp7C5S9S0D9B0S9S0D9.jpg", "TV Shows", "2016", "8.7", "4 Seasons", "Netflix"),
            MediaItem("7", "The Mandalorian", "The travels of a lone bounty hunter in the outer reaches of the galaxy.", "https://image.tmdb.org/t/p/w500/eEUE7proxyBqhveY8679p968T2I.jpg", "https://image.tmdb.org/t/p/original/8S9S0D9B0S9S0D9B0S9S0D9.jpg", "TV Shows", "2019", "8.7", "3 Seasons", "Disney+")
        )
    }
    
    fun getUpNext(): List<MediaItem> {
        return listOf(
            MediaItem("8", "Breaking Bad", "A high school chemistry teacher diagnosed with inoperable lung cancer turns to manufacturing and selling methamphetamine.", "https://image.tmdb.org/t/p/w500/ggm8bbTV76p9v35p3Lsh3v8PslS.jpg", "https://image.tmdb.org/t/p/original/ts86vU96Y8fW9pL8zD9eXp7V.jpg", "Up Next", "2008", "9.5", "5 Seasons", "AMC"),
            MediaItem("9", "Better Call Saul", "The trials and tribulations of criminal lawyer Jimmy McGill.", "https://image.tmdb.org/t/p/w500/fC2SclXvyp9akUo2SduqAsm6m6d.jpg", "https://image.tmdb.org/t/p/original/7uRb07a08v0n3S80Iayf39vUInA.jpg", "Up Next", "2015", "8.9", "6 Seasons", "AMC")
        )
    }
}
