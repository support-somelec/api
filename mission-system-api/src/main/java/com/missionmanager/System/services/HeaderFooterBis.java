package com.missionmanager.System.services;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;

import javax.imageio.ImageIO;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.missionmanager.System.model.MissionViewer;

import net.glxn.qrgen.javase.QRCode;

public class HeaderFooterBis extends PdfPageEventHelper {

	private PdfTemplate t;
    private Image total;
    private MissionViewer mission;
    
    public HeaderFooterBis(MissionViewer mission) {
		super();
		this.mission = mission;
	}
	public void onOpenDocument(PdfWriter writer, Document document) {
        t = writer.getDirectContent().createTemplate(30, 16);
        try {
            total = Image.getInstance(t);
            total.setRole(PdfName.ARTIFACT);
        } catch (DocumentException de) {
            throw new ExceptionConverter(de);
        }
    }
	@Override
	public void onEndPage(PdfWriter writer, Document document) {
		addHeader(writer);
        addFooter(writer);
	}
	
	
	private void addHeader(PdfWriter writer){
        PdfPTable header = new PdfPTable(2);
        try {
            // set defaults
            header.setWidths(new int[]{2, 24});
            header.setTotalWidth(527);
            header.setLockedWidth(true);
            header.getDefaultCell().setFixedHeight(40);
            header.getDefaultCell().setBorder(Rectangle.BOTTOM);
            header.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);

            // add image
           
           
            // add text
            PdfPCell text = new PdfPCell();
            text.setPaddingBottom(15);
            text.setPaddingLeft(10);
            text.setBorder(PdfPCell.NO_BORDER);
            text.setBorderColor(BaseColor.BLUE);
            text.addElement(new Phrase("SOMELEC", new Font(Font.FontFamily.HELVETICA, 20)));
            text.addElement(new Phrase("SOCIETE MAURITANIENNE D'ELECTRICITE", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("SOCIETE AU CAPITAL DE 14 736 416 590 MRU", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("siége social : illot C-lot N121-Avenue Boubacar Ben Amer", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("Ksar-Nouakchott-Mauritanie", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("BP:355-Tél:+222 45 25 67 83/FAX:+222 45 25 39 95", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("R.C:N35699/NIF 30500075", new Font(Font.FontFamily.HELVETICA, 12)));
            text.addElement(new Phrase("E-mail:somelec@somelec.mr", new Font(Font.FontFamily.HELVETICA, 12)));
          //  text.addElement(new Phrase("https://memorynotfound.com", new Font(Font.FontFamily.HELVETICA, 8)));
            header.addCell(text);

            Image logo = Image.getInstance(HeaderFooter.class.getResource("/logo.jpg"));
            logo.scaleToFit(50, 50);
            header.addCell(logo);
            
            // write content
            header.writeSelectedRows(0, -1, 34, 803, writer.getDirectContent());
        } catch(DocumentException de) {
            throw new ExceptionConverter(de);
        } catch (MalformedURLException e) {
            throw new ExceptionConverter(e);
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    private void addFooter(PdfWriter writer){
        PdfPTable footer = new PdfPTable(3);
        try {
            // set defaults
            footer.setWidths(new int[]{24, 2, 1});
            footer.setTotalWidth(527);
            footer.setLockedWidth(true);
            footer.getDefaultCell().setFixedHeight(40);
            footer.getDefaultCell().setBorder(Rectangle.TOP);
            footer.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);

            // add copyright
            footer.addCell(new Phrase("\u00A9 www.somelec.mr", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD)));

            // add current page count
            footer.getDefaultCell().setHorizontalAlignment(Element.ALIGN_RIGHT);
            footer.addCell(new Phrase(String.format("Page %d of", writer.getPageNumber()), new Font(Font.FontFamily.HELVETICA, 8)));

            // add placeholder for total page count
            PdfPCell totalPageCount = new PdfPCell(total);
            totalPageCount.setBorder(Rectangle.TOP);
            totalPageCount.setBorderColor(BaseColor.LIGHT_GRAY);
            footer.addCell(totalPageCount);

            // write page
            PdfContentByte canvas = writer.getDirectContent();
            canvas.beginMarkedContentSequence(PdfName.ARTIFACT);
            footer.writeSelectedRows(0, -1, 34, 50, canvas);
            canvas.endMarkedContentSequence();
        } catch(DocumentException de) {
            throw new ExceptionConverter(de);
        }
    }
    public static BufferedImage generateQRCodeImage(String barcodeText) throws Exception {
    	ByteArrayOutputStream stream = QRCode.from(barcodeText)
          .withSize(400, 400)
          .stream();
        ByteArrayInputStream bis = new ByteArrayInputStream(stream.toByteArray());

        return ImageIO.read(bis);
    }
   
}
