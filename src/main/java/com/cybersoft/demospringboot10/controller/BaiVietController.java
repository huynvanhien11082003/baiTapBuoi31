package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/baiviet")
public class BaiVietController {
    /**
     *  2 loại truyền
     *  - Tham số truyền trên URL :
     *          *   Query param: ?keyvalue&key=value (GET)
     *          *   PathVariable: Đóng vai trò là một đường dẫn. /baiviet/thoi-su (Toàn bộ phương thức)
     *
     *
     *  - Truyền ngầm : POST, PUT, DELETE
     *          5 loại nhưng chỉ xài 2 loại là raw và form-data
     * @RequestParam : Quy định tham số mà client bắt buộc ( mặc định ) phải truyền lên
     */
    @GetMapping
    public ResponseEntity<String> getProduct(@RequestParam String idProduct)
    {
        return ResponseEntity.ok("Hello Restful API" + idProduct);
    }
    @PostMapping
    public ResponseEntity<String> insertProduct(@RequestParam String nameProduct, @RequestParam String desc)
    {
        return ResponseEntity.ok("Insert product" + nameProduct + " - " + desc);
    }

    @GetMapping("/{idProduct}")
    public ResponseEntity<String> getDetailProduct(@PathVariable String idProduct)
    {
        return ResponseEntity.ok("Detail Product " + idProduct);
    }

    @DeleteMapping("/{idProduct}")
    ResponseEntity<Product> deleteProduct(@PathVariable String idProduct , @RequestParam String nameProduct)
    {

        Product product = new Product();
        product.setIdProduct(idProduct);
        product.setNameProduct(nameProduct);


        return ResponseEntity.ok(product);
    }

    @PutMapping
    ResponseEntity<Product> updateProduct(@RequestBody Product product){

        return  ResponseEntity.ok(product);
    }

}
