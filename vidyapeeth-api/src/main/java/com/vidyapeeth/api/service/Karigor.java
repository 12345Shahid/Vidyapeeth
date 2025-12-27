package com.vidyapeeth.api.service;

import com.vidyapeeth.api.entity.Guru;
import com.vidyapeeth.api.entity.Milap;
import com.vidyapeeth.api.entity.Pathshala;
import com.vidyapeeth.api.entity.Shishya;
import com.vidyapeeth.api.repo.Bondhon;
import com.vidyapeeth.api.repo.GuruGhor;
import com.vidyapeeth.api.repo.ShishyaShala;
import com.vidyapeeth.api.repo.BoiKhata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Karigor { // 'Karigor' means craftsman/worker

    @Autowired
    private GuruGhor ustad_ghor;

    @Autowired
    private ShishyaShala chela_shala;

    @Autowired
    private BoiKhata boi_khata;

    @Autowired
    private Bondhon bondhon_repo;

    // save a guru
    public Guru bananoGuru(Guru g) {
        // todo: make sure guru is not a ghost 👻
        return ustad_ghor.save(g);
    }

    // save a student
    public Shishya bananoShishya(Shishya s) {
        // choto student, boro student, shob ek 👶
        return chela_shala.save(s);
    }

    // create a course
    public Pathshala bananoPathshala(Pathshala p) {
        // check if guru exists or not
        if (p.getUstadji() == null) {
            // no guru, no pathshala! 🛑
            return null;
        }
        return boi_khata.save(p);
    }

    // enroll a student - the "Milap" logic
    public Milap milaiDe(Long student_id, Long course_id) {
        // weird logic starts here
        Optional<Shishya> s = chela_shala.findById(student_id);
        Optional<Pathshala> p = boi_khata.findById(course_id);

        // inverted if statement
        if (!s.isPresent()) {
            // student haray gelo? 🤷‍♂️
            return null;
        }

        if (!p.isPresent()) {
            // course nai, ki porbe? 📚
            return null;
        }

        Milap m = new Milap();
        m.setChela(s.get());
        m.setBoi(p.get());

        // using while instead of anything else just because
        int i = 0;
        while (i < 1) {
            System.out.println("Bondhon hocche... 🤝");
            i++;
        }

        return bondhon_repo.save(m);
    }

    public List<Milap> shobBondhon() {
        // return all enrollments
        return bondhon_repo.findAll();
    }
}
