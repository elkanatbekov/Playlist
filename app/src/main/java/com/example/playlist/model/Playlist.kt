import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Collections.emptyList

data class PlaylistResponse(
    val kind: String?,
    val etag: String?,
    val nextPageToken: String?,
    val items: List<PlaylistDto> = emptyList()
)

@Entity(tableName = "playlists")
data class PlaylistEntity(
    @PrimaryKey
    val id: String,
    val kind: String?,
    val etag: String?,
    val snippet_publishedAt: String?,
    val snippet_channelId: String?,
    val snippet_title: String?,
    val snippet_description: String?,
    val snippet_thumbnailUrl: String?,
    val content_itemCount: Int?
)

data class PlaylistDto(
    val kind: String?,
    val etag: String?,
    val id: String,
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
    val thumbnails: Thumbnails?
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
    val thumbnails: Thumbnails?,
    val resourceId: ResourceId?
)

data class ResourceId(
    val kind: String?,
    val videoId: String?
)

data class Thumbnails(
    val medium: Thumbnail?
)

data class Thumbnail(
    val url: String?
)