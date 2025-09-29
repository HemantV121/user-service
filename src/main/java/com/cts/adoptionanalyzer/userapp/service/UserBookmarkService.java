package com.cts.adoptionanalyzer.userapp.service;

import com.cts.adoptionanalyzer.userapp.client.BookmarkServiceFeignClient;
import com.cts.adoptionanalyzer.userapp.dto.BookmarkDTO;
import com.cts.adoptionanalyzer.userapp.dto.UserBookmarkDTO;
import com.cts.adoptionanalyzer.userapp.dto.UserDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserBookmarkService {
    private final UserService service;
    private final BookmarkServiceFeignClient feignClient;
    public UserBookmarkService( UserService service, BookmarkServiceFeignClient feignClient) {
        this.service= service;
        this.feignClient = feignClient;
    }

    public UserBookmarkDTO getBookmark(String username){
        UserDTO userDTO = service.getUserByName(username);
        List<BookmarkDTO> dtos = feignClient.getBookmarkByUserId(userDTO.id().toString());
        return new UserBookmarkDTO(userDTO.id(),username,dtos);
    }
}
