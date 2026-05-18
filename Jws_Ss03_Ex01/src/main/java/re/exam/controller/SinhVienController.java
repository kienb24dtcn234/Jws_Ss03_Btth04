package re.exam.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import re.exam.model.SinhVien;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public List<SinhVien> getDanhSachSinhVien() {

        List<SinhVien> ds = new ArrayList<>();

        ds.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        ds.add(new SinhVien("SV002", "Tran Thi B", 7.8));
        ds.add(new SinhVien("SV003", "Le Van C", 9.0));

        return ds;
    }
}

