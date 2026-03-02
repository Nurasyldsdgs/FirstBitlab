package org.example.itemsbitlab.HomeController;
import org.example.itemsbitlab.DBManager.DATABASE;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class Itemcontroller {
@GetMapping(value = "/")
    public String getMain(Model model){
    model.addAttribute("it",DATABASE.getItem());
    return "main";
  }
}
