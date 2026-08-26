package backend.friend_list.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.ui.Model;
import backend.friend_list.domain.Friend;

@Controller
public class FriendController {
    private List<Friend> friends = new ArrayList<>();

    public FriendController() {
        friends.add(new Friend("Minna", "Minnanen"));
        friends.add(new Friend("Tanja", "Tanjanen"));
        friends.add(new Friend("Jukka", "Jukkanen"));
    }
    
    @GetMapping("/friends")
    public String showFriends(Model model) {

        model.addAttribute("friends", friends);
        
        return "friends";
    }

    /* @GetMapping("/add")
    public String showAddFriendForm() {
        return "add";
    } */

    @PostMapping("/friends")
    public String addFriend(

        @RequestParam String firstName,
        @RequestParam String lastName) {
             Friend friend = new Friend(firstName, lastName);
             friends.add(friend);
            return "redirect:/friends";
        }
        
}