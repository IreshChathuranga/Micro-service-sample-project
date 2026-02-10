package lk.ijse.orderservice.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/details")
    public ResponseEntity<?> getDetails() {
        return new ResponseEntity<>(
                "Order serverice up" , HttpStatus.OK
        );
    }

    @GetMapping("/health")
    public ResponseEntity<?> getHealths() {
        return new ResponseEntity<>(
                "Order serverice health good" , HttpStatus.OK
        );
    }

    @GetMapping("/call-inventory")
    public ResponseEntity<?> callToInventory() {
        String URL = "http://inventory-server/api/v1/inventory/details";
        String response = restTemplate.getForObject(  URL,String.class);

        System.out.println("Inventory response:"+response);

        return new ResponseEntity<>("From Order service call to the Inventory service"+ response,HttpStatus.OK);
    }
}
