package ink.garry.catapi.controller;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CatController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("status", "ok");
        res.put("service", "cat-api");
        res.put("timestamp", Instant.now().toString());
        return res;
    }

    @GetMapping("/meow")
    public Map<String, Object> meow() {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("message", "meow");
        return res;
    }
}

