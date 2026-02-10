package lk.ijse.inventoryserver.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    @GetMapping("/details")
    public ResponseEntity<?> getDetails() {
        return new ResponseEntity<>(
                "Invenroy serverice up" , HttpStatus.OK
        );
    }

    @GetMapping("/health")
    public ResponseEntity<?> getHealths() {
        return new ResponseEntity<>(
                "Invenroy serverice health good" , HttpStatus.OK
        );
    }
}
