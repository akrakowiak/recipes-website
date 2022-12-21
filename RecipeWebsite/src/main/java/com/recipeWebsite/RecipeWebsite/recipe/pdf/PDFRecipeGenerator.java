package com.recipeWebsite.RecipeWebsite.recipe.pdf;


import com.lowagie.text.DocumentException;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeReadDto;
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
import java.util.Date;

import static org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath;

@Slf4j
@RequiredArgsConstructor
@Component
public class PDFRecipeGenerator {

    private static final String FONT_URL = "/resources/assets/fonts/sansation/Sansation_Regular.ttf";
    private final TemplateEngine templateEngine;
    private final ServletContext servletContext;


    public File generateFile(RecipeReadDto recipe) throws IOException, DocumentException {
        String serverUrl = fromCurrentContextPath().build().toUriString();
        Context context = new Context();
        context.setVariable("recipe", recipe);
        context.setVariable("imageUrl", serverUrl + "/recipes/image/" + recipe.getId());
        String pdfContent = templateEngine.process("recipe-pdf", context);

        String fileName = new Date().getTime() + ".pdf";
        String filePath = servletContext.getRealPath("/") + fileName;

        ITextRenderer renderer = new ITextRenderer();
        ITextFontResolver fontResolver = renderer.getFontResolver();
        fontResolver.addFont(serverUrl + FONT_URL,true);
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
