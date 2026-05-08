package com.re.bookmanagement.controller;

import com.re.bookmanagement.dto.BookFormDTO;
import com.re.bookmanagement.model.Book;
import com.re.bookmanagement.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/book")
public class BookController {
    private final BookService service;
    private final String uploadDir = "C:/upload/";

    @Autowired
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String getBooks(@RequestParam(name = "keyword", defaultValue = "") String keyword, Model model) {
        List<Book> books = service.filteredBook(keyword);
        if (books.isEmpty()) {
            if (keyword != null && !keyword.trim().isEmpty()) {
                model.addAttribute("msg", "Không tìm thấy sách phù hợp.");
            } else {
                model.addAttribute("msg", "Chưa có sách nào được tạo.");
            }
        } else {
            model.addAttribute("books", books);
        }

        model.addAttribute("keyword", keyword);

        return "/page/book/index";
    }

    @GetMapping("/form")
    public String addNewBook(Model model) {
        model.addAttribute("bookForm", new BookFormDTO());
        model.addAttribute("keyword", "");
        return "/page/book/form";
    }

    @PostMapping("/save")
    public String saveToRepo(
            @Valid @ModelAttribute("bookForm") BookFormDTO bookForm,
            BindingResult result,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model,
            RedirectAttributes redirectAttributes) throws IOException {

        MultipartFile imageFile = bookForm.getCoverImage();
        if (bookForm.getId() == 0 && (imageFile == null || imageFile.isEmpty())) {
            result.rejectValue("coverImage", "image.empty", "Yêu cầu file!");
        }

        if (result.hasErrors()) {
            model.addAttribute("keyword", keyword);
            return "/page/book/form";
        }

        String fileName = null;
        if (imageFile != null && !imageFile.isEmpty()) {
            fileName = imageFile.getOriginalFilename();
            File dest = new File(uploadDir + fileName);
            imageFile.transferTo(dest);
        }

        String imagePath = bookForm.getExistingImage();
        if (fileName != null) {
            imagePath = "/upload/" + fileName;
        }

        Book pr = new Book();
        pr.setId(bookForm.getId());
        pr.setTitle(bookForm.getTitle());
        pr.setCoverImage(imagePath);
        pr.setAuthor(bookForm.getAuthor());
        pr.setQuantity(bookForm.getQuantity());

        service.saveToRepo(pr);

        redirectAttributes.addAttribute("keyword", keyword);
        return "redirect:/book/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteProject(
            @PathVariable("id") long id,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            RedirectAttributes redirectAttributes) {
        service.delete(id);
        redirectAttributes.addAttribute("keyword", keyword);
        return "redirect:/book/list";
    }

    @GetMapping("/edit/{id}")
    public String editProject(
            @PathVariable("id") long id,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model) {
        Book book = service.findById(id);
        if (book == null) {
            return "redirect:/book/list";
        }

        BookFormDTO dto = new BookFormDTO();
        dto.setId(book.getId());
        dto.setAuthor(book.getAuthor());
        dto.setQuantity(book.getQuantity());
        dto.setTitle(book.getTitle());
        dto.setExistingImage(book.getCoverImage());
        model.addAttribute("bookForm", dto);
        model.addAttribute("keyword", keyword);
        return "/page/book/form";
    }
}
