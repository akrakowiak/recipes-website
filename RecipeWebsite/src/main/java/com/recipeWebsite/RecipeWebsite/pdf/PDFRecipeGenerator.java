package com.recipeWebsite.RecipeWebsite.pdf;

import com.lowagie.text.DocumentException;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.layout.SharedContext;
import org.xhtmlrenderer.pdf.ITextFontResolver;
import org.xhtmlrenderer.pdf.ITextRenderer;

import javax.servlet.ServletContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Base64;
import java.util.Date;

@Slf4j
@RequiredArgsConstructor
@Component
public class PDFRecipeGenerator {
    private final TemplateEngine templateEngine;
    private final ServletContext servletContext;

    private String replaceNetworkImageToBase64(String imageUrl) throws IOException{
        URL url = new URL(imageUrl);
        InputStream inputStream =  url.openStream();
        return Base64.getEncoder().encodeToString(inputStream.readAllBytes());
    }

    public File generateFile(RecipeDetail recipe) throws IOException, DocumentException {
        Context context = new Context();
        context.setVariable("recipe", recipe);
        context.setVariable("base64Image", replaceNetworkImageToBase64(recipe.getImage()));
        String pdfContent = templateEngine.process("recipe-pdf", context);

        String fileName = new Date().getTime() + ".pdf";
        String filePath = servletContext.getRealPath("/") + fileName;

        ITextRenderer renderer = new ITextRenderer();
        ITextFontResolver fontResolver = renderer.getFontResolver();
        fontResolver.addFont("http://localhost:5000/resources/assets/fonts/sansation/Sansation_Regular.ttf", true);
        SharedContext sharedContext = renderer.getSharedContext();
        sharedContext.setPrint(true);
        sharedContext.setInteractive(true);

        renderer.setDocumentFromString(pdfContent);
        renderer.layout();
        renderer.createPDF(new FileOutputStream(filePath), true);

        log.info("pdf file generated (path = {})", filePath);
        return new File(filePath);
    }
}
