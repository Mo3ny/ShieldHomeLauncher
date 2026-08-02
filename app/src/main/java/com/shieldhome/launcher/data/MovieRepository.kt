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
            MediaItem(
                "1",
                "Inception",
                "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.",
                "https://image.tmdb.org/t/p/w500/9gk7ad91unvH199j09p1Uup8P9h.jpg",
                "https://image.tmdb.org/t/p/original/s3TBrFFO0wAB0u2RtMVP43AI8V9.jpg",
                "Sci-Fi",
                "2010",
                "8.8",
                "2h 28m",
                "Warner Bros",
                "4K"
            ),
            MediaItem(
                "2",
                "Interstellar",
                "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival. A gripping sci-fi epic about love, sacrifice and survival.",
                "https://image.tmdb.org/t/p/w500/gEU2QvYvT6fdDcYv9nH6jsbtSwI.jpg",
                "https://image.tmdb.org/t/p/original/6FKHM82MYGetKSmmyaOH8Qdx8f1.jpg",
                "Sci-Fi",
                "2014",
                "8.7",
                "2h 49m",
                "Warner Bros",
                "4K"
            ),
            MediaItem(
                "3",
                "The Dark Knight",
                "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests.",
                "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDp9QvSksvpkp7r3HME.jpg",
                "https://image.tmdb.org/t/p/original/8QAB35dwYQZfRBJ1A8K9z6F3eKD.jpg",
                "Action",
                "2008",
                "9.0",
                "2h 32m",
                "Warner Bros",
                "4K"
            ),
            MediaItem(
                "4",
                "The Matrix",
                "A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers.",
                "https://image.tmdb.org/t/p/w500/f89U3Y9S76sb97MaVFgFPTSbc97.jpg",
                "https://image.tmdb.org/t/p/original/u9nByB3K0Y9JnYNGc5qMLHysBIa.jpg",
                "Sci-Fi",
                "1999",
                "8.7",
                "2h 16m",
                "Warner Bros",
                "4K"
            ),
            MediaItem(
                "10",
                "Oppenheimer",
                "The story of American scientist J. Robert Oppenheimer and his role in the development of the atomic bomb.",
                "https://image.tmdb.org/t/p/w500/8Gxv8gSFCU0XGDykEGClnuanen8.jpg",
                "https://image.tmdb.org/t/p/original/QoNc1p0sD4vjVy0c5W7rhYucCgH.jpg",
                "Drama",
                "2023",
                "8.5",
                "3h 1m",
                "Universal",
                "4K"
            )
        )
    }

    fun getPopularShows(): List<MediaItem> {
        return listOf(
            MediaItem(
                "5",
                "The Last of Us",
                "After a global pandemic destroys civilization, a hardened survivor takes charge of a 14-year-old girl who may be humanity's last hope.",
                "https://image.tmdb.org/t/p/w500/uKVHBwwS3p51z8yFyNhHqKyZi8h.jpg",
                "https://image.tmdb.org/t/p/original/dDlEmu3EZ0Bhrd2fy8fYxoL2z0d.jpg",
                "Drama",
                "2023",
                "8.9",
                "1 Season",
                "HBO",
                "4K"
            ),
            MediaItem(
                "6",
                "Stranger Things",
                "When a young boy vanishes, a small town uncovers a mystery involving secret experiments, terrifying supernatural forces and strange creatures.",
                "https://image.tmdb.org/t/p/w500/49WJfev0moxm9Zp668nqpS3STqK.jpg",
                "https://image.tmdb.org/t/p/original/c6Ho0iEz0GSuVTVQ4h91McWl54P.jpg",
                "Sci-Fi",
                "2016",
                "8.8",
                "4 Seasons",
                "Netflix",
                "4K"
            ),
            MediaItem(
                "7",
                "The Mandalorian",
                "The travels of a lone bounty hunter in the outer reaches of the galaxy, far from the authority of the New Republic.",
                "https://image.tmdb.org/t/p/w500/eEUE7proxyBqhveY8679p968T2I.jpg",
                "https://image.tmdb.org/t/p/original/x4UkhIQuHIJyewQsf1TjCZE6DTO.jpg",
                "Sci-Fi",
                "2019",
                "8.7",
                "3 Seasons",
                "Disney+",
                "4K"
            ),
            MediaItem(
                "11",
                "The Crown",
                "Follows the political rivalries and romance of Queen Elizabeth II and her establishment of a world leadership during the post-war era.",
                "https://image.tmdb.org/t/p/w500/4U7qiMy8D2B0w20DMH7EBB5B2ZB.jpg",
                "https://image.tmdb.org/t/p/original/88pIAMXg7YB4kfqEhRQP392aLOL.jpg",
                "Drama",
                "2016",
                "8.6",
                "5 Seasons",
                "Netflix",
                "4K"
            )
        )
    }

    fun getUpNext(): List<MediaItem> {
        return listOf(
            MediaItem(
                "8",
                "Breaking Bad",
                "A high school chemistry teacher diagnosed with inoperable lung cancer turns to manufacturing and selling methamphetamine with a former student.",
                "https://image.tmdb.org/t/p/w500/ggJOPiHFCiB1z9y8OGvDp9Np0iR.jpg",
                "https://image.tmdb.org/t/p/original/xnS5sAKmI6O1UX5c9sFqALH8dl1.jpg",
                "Drama",
                "2008",
                "9.5",
                "5 Seasons",
                "AMC",
                "4K"
            ),
            MediaItem(
                "9",
                "Better Call Saul",
                "The trials and tribulations of criminal lawyer Jimmy McGill in his struggle to rise in the legal profession under the tutelage of respectable lawyer Kim Wexler.",
                "https://image.tmdb.org/t/p/w500/fC2SclXvyp9akUo2SduqAsm6m6d.jpg",
                "https://image.tmdb.org/t/p/original/ApN1bgoWhy1Eo3Yh8LfhISqYSYM.jpg",
                "Drama",
                "2015",
                "9.3",
                "6 Seasons",
                "AMC",
                "4K"
            ),
            MediaItem(
                "12",
                "Game of Thrones",
                "Nine noble families fight for control over the lands of Westeros, while an ancient enemy returns after being dormant for millennia.",
                "https://image.tmdb.org/t/p/w500/u3bZgnrm11QwQ6VAtUVKUk_yvv.jpg",
                "https://image.tmdb.org/t/p/original/lJJsX9XF8pAI8W8xzJXjk5d1IW4.jpg",
                "Drama",
                "2011",
                "9.2",
                "8 Seasons",
                "HBO",
                "4K"
            )
        )
    }
}
