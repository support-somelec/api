package com.missionmanager.System.services;



import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.CMYKColor;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.missionmanager.System.model.Mission;

public class PdfGenerator {

  public void generate(Mission mission, HttpServletResponse response) throws DocumentException, IOException {

    // Creating the Object of Document

    Document document = new Document(PageSize.A4);

    // Getting instance of PdfWriter

    PdfWriter.getInstance(document, response.getOutputStream());

    // Opening the created document to change it

    document.open();

    // Creating font

    // Setting font style and size

    Font fontTiltle = FontFactory.getFont(FontFactory.TIMES_ROMAN);

    fontTiltle.setSize(20);

    // Creating paragraph

    Paragraph paragraph1 = new Paragraph("Ordre de Mission", fontTiltle);

    // Aligning the paragraph in the document

    paragraph1.setAlignment(Paragraph.ALIGN_CENTER);

    // Adding the created paragraph in the document

    document.add(paragraph1);

    // Creating a table of the 4 columns

    Paragraph paragraph2 = new Paragraph(mission.getTitre_mission(), fontTiltle);

    document.add(paragraph2);
    document.close();

  }

}