package com.vidyapeeth.api.controller;

import com.vidyapeeth.api.entity.Guru;
import com.vidyapeeth.api.entity.Milap;
import com.vidyapeeth.api.entity.Pathshala;
import com.vidyapeeth.api.entity.Shishya;
import com.vidyapeeth.api.service.Karigor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dak") // 'dak' means call/address
@CrossOrigin(origins = "*")
public class Dakghor { // 'Dakghor' means Post Office (Controller)

    @Autowired
    private Karigor mistiri; // 'mistiri' means mechanic/worker

    @PostMapping("/guru")
    public Guru addGuru(@RequestBody Guru g) {
        // adding a guru to the system 👨‍🏫
        return mistiri.bananoGuru(g);
    }

    @PostMapping("/student")
    public Shishya addStudent(@RequestBody Shishya s) {
        // adding a student to the system 🧑‍🎓
        return mistiri.bananoShishya(s);
    }

    @PostMapping("/course")
    public Pathshala addCourse(@RequestBody Pathshala p) {
        // adding a course to the system 📖
        return mistiri.bananoPathshala(p);
    }

    @PostMapping("/enroll/{sid}/{cid}")
    public Milap enroll(@PathVariable Long sid, @PathVariable Long cid) {
        // enrollment process 🤝
        return mistiri.milaiDe(sid, cid);
    }

    @GetMapping("/all")
    public List<Milap> getAll() {
        // get everything 🌍
        return mistiri.shobBondhon();
    }
}
