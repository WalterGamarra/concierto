package com.example.concerts.controllers;


import com.example.concerts.services.QrGeneratorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConciertoController {

    @Value("${app.url.base}")
    private String baseUrl;

    private final QrGeneratorService qrService;

    public ConciertoController(QrGeneratorService qrService) {
        this.qrService = qrService;
    }

    // El programa del concierto (página pública que ve el público)
    @GetMapping("/programa")
    public String programa(Model model) {
        model.addAttribute("baseUrl", baseUrl);
        return "programa";
    }

    // Página de administración: muestra el QR para imprimir/compartir
    @GetMapping("/admin/qr")
    public String verQr(Model model) {
        model.addAttribute("qrUrl", baseUrl + "/qr-imagen");
        model.addAttribute("programaUrl", baseUrl + "/programa");
        return "qr";
    }

    // Endpoint que devuelve la imagen PNG del QR
    @GetMapping(value = "/qr-imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> qrImagen() throws Exception {
        String url = baseUrl + "/programa";
        byte[] qrBytes = qrService.generarQr(url, 300, 300);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(qrBytes);
    }
}