package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

@Service
public class VisitorsService {

    private static final Logger log = LoggerFactory.getLogger(VisitorsService.class);

    public List<Visitors> getAllVisitors() throws IOException {

        log.info("Reading CSV file...");

        // Your CSV reading logic
        // if exception happens, it will also go to log file
        try (FileReader reader = new FileReader("C:\\Users\\nirma\\OneDrive\\Desktop\\readcsv\\people-10000.csv")) {
            var csvToBean = new com.opencsv.bean.CsvToBeanBuilder<Visitors>(reader)
                    .withType(Visitors.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();

            List<Visitors> visitors = csvToBean.parse();
            log.info("Loaded {} visitors from CSV", visitors.size());
            return visitors;
        }
    }
}
