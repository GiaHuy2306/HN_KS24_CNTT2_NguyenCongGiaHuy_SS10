package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static List<TaskItem> taskList = new ArrayList<>();

    static {
        taskList.add(new TaskItem("1", "Task 1", LocalDate.now(), "Medium"));
    }

    @GetMapping
    public String showTaskList(Model model) {
        model.addAttribute("taskList", taskList);
        return "taskList";
    }

    @PostMapping("/form")
    public String addTask(@Valid @ModelAttribute TaskItem taskItem,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {

    if (bindingResult.hasErrors()){
        return "redirect:/tasks";
    }


    model.addAttribute("taskItem", taskItem);
        return "redirect:/tasks";
    }
}
