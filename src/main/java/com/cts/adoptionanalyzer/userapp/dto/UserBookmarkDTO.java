package com.cts.adoptionanalyzer.userapp.dto;

import java.util.List;

public record UserBookmarkDTO(Long id, String userName, List<BookmarkDTO> bookmarks) {
}
