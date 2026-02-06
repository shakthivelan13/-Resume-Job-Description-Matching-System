package com.example.resumeScore.service.extractor;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.boot.autoconfigure.ssl.SslProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
@Service
public class PdfLineExtractor {

    public List<String> extractLines(MultipartFile pdfFile) throws Exception {


        try (PDDocument document = PDDocument.load(pdfFile.getInputStream())) {

            LayoutAwareTextStripper stripper =
                    new LayoutAwareTextStripper();

            stripper.getText(document); // triggers writeString
            return stripper.getLines();
        }
    }
}

