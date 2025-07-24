data class PlaylistResponse(
    val kind: String?,
    val etag: String?,
    val nextPageToken: String?,
    val items: List<Playlist> = emptyList()
)

data class Playlist(
    val kind: String?,
    val etag: String?,
    val id: String?,
    val snippet: Snippet?,
    val contentDetails: ContentDetails?
)

data class ContentDetails(
    val itemCount: Int?
)

data class Snippet(
    val publishedAt: String?,
    val channelId: String?,
    val title: String?,
    val description: String?,
    val thumbnails: Thumbnails = Thumbnails()
)

data class PlaylistItemResponse(
    val kind: String?,
    val etag: String?,
    val nextPageToken: String?,
    val items: List<PlaylistItem> = emptyList()
)

data class PlaylistItem(
    val kind: String?,
    val etag: String?,
    val id: String?,
    val snippet: VideoSnippet?,
)

data class VideoSnippet(
    val publishedAt: String?,
    val channelId: String?,
    val title: String?,
    val description: String?,
    val thumbnails: Thumbnails = Thumbnails(),
    val resourceId: ResourceId?
)

data class ResourceId(
    val kind: String?,
    val videoId: String?
)

data class Thumbnails(
    val medium: Thumbnail = Thumbnail()
)

data class Thumbnail(
    val url: String = ""
)
