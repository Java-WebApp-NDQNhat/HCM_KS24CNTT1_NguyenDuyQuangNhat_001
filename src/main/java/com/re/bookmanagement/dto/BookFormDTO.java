package com.re.bookmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class BookFormDTO {
    private long id;

    @NotBlank(message = "Bắt buộc nhập, không được khoảng trắng")
    @Size(max = 100, min = 3, message = "Độ dài cho phép từ 3 đến 100 ký tự")
    private String title;

    @NotBlank(message = "Bắt buộc nhập, không được khoảng trắng")
    private String author;

    @Min(message = "Phải là số nguyên và lớn hơn hoặc bằng 0", value = 0)
    private int quantity;

    private MultipartFile coverImage;

    private String existingImage;

    public BookFormDTO(long id, String title, String author, int quantity, MultipartFile coverImage, String existingImage) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
        this.existingImage = existingImage;
    }

    public BookFormDTO() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public MultipartFile getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(MultipartFile coverImage) {
        this.coverImage = coverImage;
    }

    public String getExistingImage() {
        return existingImage;
    }

    public void setExistingImage(String existingImage) {
        this.existingImage = existingImage;
    }
}
