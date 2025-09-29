package com.cts.adoptionanalyzer.userapp.api;

import com.cts.adoptionanalyzer.userapp.dto.ChangePasswordDTO;
import com.cts.adoptionanalyzer.userapp.dto.UserBookmarkDTO;
import com.cts.adoptionanalyzer.userapp.dto.UserDTO;
import com.cts.adoptionanalyzer.userapp.service.UserBookmarkService;
import com.cts.adoptionanalyzer.userapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/user")
public class UserApi {

    private final UserService service;
    private final UserBookmarkService userBookmarkService;

    public UserApi( UserService service, UserBookmarkService userBookmarkService) {
        this.userBookmarkService = userBookmarkService;
        this.service= service;
    }

    @GetMapping("/name/{username}")
    public UserDTO getUserById(@PathVariable String username){
        return service.getUserByName(username);
    }

    @PatchMapping("/id/{id}")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public UserDTO updateUser(@PathVariable Long id, @RequestBody UserDTO dto){
        return service.updateUserById(id,dto);
    }

    @PatchMapping("/pwd")
    public String updatePassword(@RequestBody ChangePasswordDTO dto){
        boolean flag = service.changePassword(dto);
        return "Password successfully updated for user"+flag;
    }

    @GetMapping("/bookmark/{username}")
    public UserBookmarkDTO getBookmark(@PathVariable String username){
       return userBookmarkService.getBookmark(username);
    }
}
