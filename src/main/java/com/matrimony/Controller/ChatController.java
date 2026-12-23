
package com.matrimony.Controller;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Profile("NextPhase")
@RestController
@RequestMapping("/api/chats")
public class ChatController {

}
