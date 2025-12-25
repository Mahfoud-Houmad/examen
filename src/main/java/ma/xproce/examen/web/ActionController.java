package ma.xproce.examen.web;

import ma.xproce.examen.dao.entities.Action;
import ma.xproce.examen.dao.entities.Don;
import ma.xproce.examen.service.IActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ActionController {

    @Autowired
    private IActionService actionService;

    @GetMapping("/dons")
    public String dons(@RequestParam Long id,  Model model) {
        List<Don> dons = actionService.getDonsByActionId(id);
        model.addAttribute("listDons" , dons);
        return "actions";
    }

    @GetMapping("/actions")
    public String Actions(Model model) {
        List<Action> actions = actionService.getActions();
        model.addAttribute("listActions" , actions);
        return "actions";
    }

    @PostMapping("/saveAction")
    public String saveAction(@ModelAttribute Action action) {
        actionService.saveAction(action);
        return "redirect:/actions";
    }
}
