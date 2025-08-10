package com.example.playlist.mappers


import PlaylistDto
import PlaylistEntity

fun PlaylistDto.toEntity(): PlaylistEntity {
    return PlaylistEntity(
        id = id,
        kind = kind,
        etag = etag,
        snippet_publishedAt = snippet?.publishedAt,
        snippet_channelId = snippet?.channelId,
        snippet_title = snippet?.title,
        snippet_description = snippet?.description,
        snippet_thumbnailUrl = snippet?.thumbnails?.medium?.url,
        content_itemCount = contentDetails?.itemCount
    )
}
