package com.missionmanager.System.services;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.missionmanager.System.entity.EventEntity;
import com.missionmanager.System.model.Agent;
import com.missionmanager.System.model.MissionViewer;
import com.missionmanager.System.model.Status;
import com.missionmanager.System.model.Vehicule;

import net.glxn.qrgen.javase.QRCode;

public class GeneratePdfReport  {

	
	
    private static final Logger logger = LoggerFactory.getLogger(GeneratePdfReport.class);

    public static ByteArrayInputStream missionReport(MissionViewer mission) {

    	Document document = new Document(PageSize.A4, 36, 36, 90, 36);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        
       
       
        try {
        	
        	String pattern = "MM-dd-yyyy";
        	SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        	String date = simpleDateFormat.format(new Date());
        	
        	Font fontDate = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

        	fontDate.setSize(10);
        	
        	Paragraph paragrapheDate =new Paragraph("Nouakchot le : "+date,fontDate);
        	paragrapheDate.setAlignment(Element.ALIGN_RIGHT);
        	paragrapheDate.setSpacingAfter(2f);
        	
        	Image qr= Image.getInstance(generateQRCodeImage("Mission "+mission.getMission().getId()),null);
         	qr.scaleToFit(100, 100);
         	qr.setAlignment(Element.ALIGN_CENTER);
           
        	
        	 Font fontTiltle = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontTiltle.setSize(15);
             Paragraph paragrapheTitle =new Paragraph("ORDRE DE MISSION : "+mission.getMission().getId(),fontTiltle);
             paragrapheTitle.setAlignment(Element.ALIGN_CENTER);
             paragrapheTitle.setSpacingAfter(10f);
             
             Font fontD = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontD.setSize(10);
             Paragraph paragrapheDateDebutMission =new Paragraph("Date de départ : "+simpleDateFormat.format(mission.getMission().getDate_debut()),fontD);
             paragrapheDateDebutMission.setAlignment(Element.ALIGN_RIGHT);
             paragrapheDateDebutMission.setSpacingAfter(1f);
             
             Paragraph paragrapheDateFinMission =new Paragraph("Date de retour : "+simpleDateFormat.format(mission.getMission().getDate_fin()),fontD);
             paragrapheDateFinMission.setAlignment(Element.ALIGN_RIGHT);
             paragrapheDateFinMission.setSpacingAfter(40f);
             
             Paragraph paragrapheTitreMission =new Paragraph("Objet : "+mission.getMission().getTitre_mission(),fontD);
             paragrapheTitreMission.setAlignment(Element.ALIGN_LEFT);
             paragrapheTitreMission.setSpacingAfter(2f);
             
             Paragraph paragrapheTrajetMission =new Paragraph("Destination : "+mission.getMission().getTrajet(),fontD);
             paragrapheTrajetMission.setAlignment(Element.ALIGN_LEFT);
             paragrapheTrajetMission.setSpacingAfter(10f);
             
             Paragraph paragrapheP =new Paragraph("Liste du Personel ",fontTiltle);
             paragrapheP.setAlignment(Element.ALIGN_CENTER);
             paragrapheP.setSpacingAfter(10f);
             
             Paragraph paragrapheV =new Paragraph("Moyen de Transport",fontTiltle);
             paragrapheV.setAlignment(Element.ALIGN_CENTER);
             paragrapheV.setSpacingAfter(10f);
             
             Paragraph paragrapheSignature =new Paragraph("Le Directeur Général Adjoint  \n\n Ahmed Ramdane Sylla",fontTiltle);
             paragrapheSignature.setAlignment(Element.ALIGN_RIGHT);
             paragrapheSignature.setSpacingBefore(10f);
             
             PdfPTable tableAgent = new PdfPTable(new float[] { 1, 2, 2 });
             Font font = new Font(Font.FontFamily.TIMES_ROMAN, 8, Font.NORMAL);

       	  tableAgent.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
       	  tableAgent.addCell("Matricule");
                 tableAgent.addCell("Nom");
                 tableAgent.addCell("Fonction");
       	  tableAgent.setHeaderRows(1);
       	  PdfPCell[] cells = tableAgent.getRow(0).getCells(); 
       	  for (int j=0;j<cells.length;j++){
       	     cells[j].setBackgroundColor(BaseColor.GRAY);
       	  }
       	  
       	  List<Agent> listAgents =mission.getList_agent();
       	  
       
       	
       	
       	  
       	  for (Agent agent : listAgents) {
       		  if(agent.getMatricule()!=null) {
       		 tableAgent.addCell(new PdfPCell(new Paragraph(agent.getMatricule().toString(), font)));
       		  }
       		  else {
       			tableAgent.addCell(""); 
       		  }
             tableAgent.addCell(new PdfPCell(new Paragraph(agent.getNom(), font)));
             tableAgent.addCell(new PdfPCell(new Paragraph(agent.getFonction(), font)));
		}
       	  
       	PdfPTable tableVehicule = new PdfPTable(new float[] { 1, 2, 2 });
       	tableVehicule.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
       	tableVehicule.addCell("Matricule");
       	tableVehicule.addCell("Type");
       	tableVehicule.addCell("Model");
       	tableVehicule.setHeaderRows(1);
     	  PdfPCell[] cellsV = tableVehicule.getRow(0).getCells(); 
     	  for (int j=0;j<cellsV.length;j++){
     		 cellsV[j].setBackgroundColor(BaseColor.GRAY);
     	  }
     	  
     	 List<Vehicule> listVehicule = mission.getList_vehicule();
     	  
     	  for (Vehicule v : listVehicule) {
     		 tableVehicule.addCell(v.getMatricule());
     		tableVehicule.addCell(v.getType());
     		tableVehicule.addCell(v.getModel());
		}
       	  
             
          PdfWriter writer = PdfWriter.getInstance(document, out);
          HeaderFooter event= new HeaderFooter(mission);
          writer.setPageEvent(event);
            document.open();
            document.add(paragrapheDate);
            document.add(paragrapheDateDebutMission);
            document.add(paragrapheDateFinMission);
           
            document.add(paragrapheTitle);
          
            
            document.add(paragrapheTitreMission);
            document.add(paragrapheTrajetMission);
            document.add(paragrapheP); 
            document.add(tableAgent);
            document.add(paragrapheV);
            
            document.add(tableVehicule);
            document.add(qr);
document.add(paragrapheSignature);

            document.close();

        } catch (DocumentException ex) {

            logger.error("Error occurred: {0}", ex);
        }
        catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        return new ByteArrayInputStream(out.toByteArray());
    }
    
    
    public static ByteArrayInputStream dfcReport(MissionViewer mission, Map<String, List<Agent>> map) {
    	
    	Document document = new Document(PageSize.A4, 36, 36, 90, 36);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.out.println(map);
        try {
        	   PdfWriter writer = PdfWriter.getInstance(document, out);
               HeaderFooter event= new HeaderFooter(mission);
               writer.setPageEvent(event);
        	 document.open();
        	 for(Map.Entry<String, List<Agent>> entry : map.entrySet()) {
        	String pattern = "MM-dd-yyyy";
        	SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        	String date = simpleDateFormat.format(new Date());
        	
        	Font fontDate = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

        	fontDate.setSize(10);
        	
        	Paragraph paragrapheDate =new Paragraph("Nouakchot le : "+date,fontDate);
        	paragrapheDate.setAlignment(Element.ALIGN_RIGHT);
        	paragrapheDate.setSpacingAfter(2f);
        	
        	
        	 Image qr= Image.getInstance(generateQRCodeImage("Mission "+mission.getMission().getId()),null);
         	qr.scaleToFit(100, 100);
         	qr.setAlignment(Element.ALIGN_CENTER);
        	
        	 Font fontTiltle = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontTiltle.setSize(15);
             
             Font fontSign = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontSign.setSize(10);
             Paragraph paragrapheTitle =new Paragraph("Piece de paiement  Mission : "+mission.getMission().getId(),fontTiltle);
             paragrapheTitle.setAlignment(Element.ALIGN_CENTER);
             paragrapheTitle.setSpacingAfter(10f);
             
            
             
             Paragraph paragrapheP =new Paragraph("Personels",fontTiltle);
             paragrapheP.setAlignment(Element.ALIGN_CENTER);
             paragrapheP.setSpacingAfter(10f);
             
           
             Paragraph paragrapheSpace =new Paragraph("Signatures",fontTiltle);
             paragrapheSpace.setAlignment(Element.ALIGN_CENTER);
             paragrapheSpace.setSpacingAfter(200f);
             
             
             
             PdfPTable tableAgent = new PdfPTable(new float[] { 4, 4, 4 ,4,4,4});
       	  tableAgent.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
       	  tableAgent.addCell("Matricule");
                 tableAgent.addCell("Nom");
                 tableAgent.addCell("Fonction");
                 tableAgent.addCell("Montant");
                 tableAgent.addCell("Banque");
                 tableAgent.addCell("Num Compte");
       	  tableAgent.setHeaderRows(1);
       	  PdfPCell[] cells = tableAgent.getRow(0).getCells(); 
       	  for (int j=0;j<cells.length;j++){
       	     cells[j].setBackgroundColor(BaseColor.GRAY);
       	  }
       	  
       	  List<Agent> listAgents = entry.getValue();
       	  
       	 System.out.println(listAgents);
       	  
       	  for (Agent agent : listAgents) {
       		  
       		  if(agent.getMatricule()!=null) {
            		 tableAgent.addCell(agent.getMatricule().toString());
            		  }
            		  else {
            			tableAgent.addCell(""); 
            		  }
             tableAgent.addCell(agent.getNom());
             tableAgent.addCell(agent.getFonction());
             tableAgent.addCell(agent.getMontant().toString());
             tableAgent.addCell(agent.getBanque());
             tableAgent.addCell(agent.getNum_compte());
		}
       	  
       
       	PdfPTable signaturDep = new PdfPTable(new float[] { 2, 2, 2 });
       	signaturDep.setSpacingBefore(150f);
       	signaturDep.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
       	signaturDep.addCell("Chef Departement");
       	signaturDep.addCell("DCBT");
       	signaturDep.addCell("DCC");
       	
       	
    	PdfPTable signaturComptable = new PdfPTable(new float[] { 1});
    	signaturComptable.setSpacingBefore(50f);
    	signaturComptable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
    	signaturComptable.addCell("Comptable");
      
     	PdfPTable signaturFinale = new PdfPTable(new float[] { 3 });
     	signaturFinale.setSpacingBefore(250f);
     	signaturFinale.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
     	signaturFinale.getDefaultCell().setBorder(0);
     	Phrase p1 = new Phrase(" Conseiller Attaché à la Direction Générale\n\nBaba SIDI", fontSign);
     	Phrase p2 = new Phrase(" Assistante CAD\n\n Oumoulemnine BAHAM  ", fontSign);
     	
     	//PdfPCell cell2 = new PdfPCell(p2);
     //	cell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
     	//cell2.setBorder(0);
     	PdfPCell cell1 = new PdfPCell(p1);
     	cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
     	cell1.setBorder(0);
     	signaturFinale.addCell(cell1);
    // 	signaturFinale.addCell(cell2);
       
             
       
           
           
            document.add(paragrapheDate);
            document.add(qr);
            document.add(paragrapheTitle);
          
            
           
            document.add(paragrapheP); 
            document.add(tableAgent);
            document.add(signaturFinale);
            document.newPage();
        	 }
           
          //  document.add(paragrapheSignature);
            document.close();

        } catch (DocumentException ex) {

            logger.error("Error occurred: {0}", ex);
        }
        catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return new ByteArrayInputStream(out.toByteArray());
    	
    }
  
    
public static ByteArrayInputStream dfcReportbis(MissionViewer mission, Map<String, List<Agent>> map) {
    	
    	Document document = new Document(PageSize.A4, 36, 36, 90, 36);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.out.println(map);
        try {
        	   PdfWriter writer = PdfWriter.getInstance(document, out);
               HeaderFooterBis event= new HeaderFooterBis(mission);
               writer.setPageEvent(event);
        	 document.open();
        	 for(Map.Entry<String, List<Agent>> entry : map.entrySet()) {
        	String pattern = "MM-dd-yyyy";
        	SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        	String date = simpleDateFormat.format(new Date());
        	
        	Font fontDate = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

        	fontDate.setSize(10);
        	
        	Paragraph paragrapheDate =new Paragraph("Nouakchot le : "+date,fontDate);
        	paragrapheDate.setAlignment(Element.ALIGN_RIGHT);
        	paragrapheDate.setSpacingAfter(2f);
        	
        	
        	 Image qr= Image.getInstance(generateQRCodeImage("Mission "+mission.getMission().getId()),null);
         	qr.scaleToFit(100, 100);
         	qr.setAlignment(Element.ALIGN_CENTER);
        	
        	 Font fontTiltle = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontTiltle.setSize(15);
             
             Font fontSign = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontSign.setSize(10);
             Paragraph paragrapheTitle =new Paragraph("Piece de paiment Mission : "+mission.getMission().getId(),fontTiltle);
             paragrapheTitle.setAlignment(Element.ALIGN_CENTER);
             paragrapheTitle.setSpacingAfter(10f);
             
            
             
             Paragraph paragrapheP =new Paragraph("Personels",fontTiltle);
             paragrapheP.setAlignment(Element.ALIGN_CENTER);
             paragrapheP.setSpacingAfter(10f);
             
           
             Paragraph paragrapheSpace =new Paragraph("Signatures",fontTiltle);
             paragrapheSpace.setAlignment(Element.ALIGN_CENTER);
             paragrapheSpace.setSpacingAfter(200f);
             
             
             
             PdfPTable tableAgent = new PdfPTable(new float[] { 4, 4, 4 ,4,4,4});
       	  tableAgent.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
       	  tableAgent.addCell("Matricule");
                 tableAgent.addCell("Nom");
                 tableAgent.addCell("Fonction");
                 tableAgent.addCell("Montant");
                 tableAgent.addCell("Banque");
                 tableAgent.addCell("Num Compte");
       	  tableAgent.setHeaderRows(1);
       	  PdfPCell[] cells = tableAgent.getRow(0).getCells(); 
       	  for (int j=0;j<cells.length;j++){
       	     cells[j].setBackgroundColor(BaseColor.GRAY);
       	  }
       	  
       	  List<Agent> listAgents = entry.getValue();
       	  
       	 System.out.println(listAgents);
       	  
       	  for (Agent agent : listAgents) {
       		  
       		  if(agent.getMatricule()!=null) {
            		 tableAgent.addCell(agent.getMatricule().toString());
            		  }
            		  else {
            			tableAgent.addCell(""); 
            		  }
             tableAgent.addCell(agent.getNom());
             tableAgent.addCell(agent.getFonction());
             tableAgent.addCell(agent.getMontant().toString());
             tableAgent.addCell(agent.getBanque());
             tableAgent.addCell(agent.getNum_compte());
		}
       	  
       
       	PdfPTable signaturDep = new PdfPTable(new float[] { 2, 2, 2 });
       	signaturDep.setSpacingBefore(150f);
       	signaturDep.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
       	signaturDep.addCell("Chef Departement");
       	signaturDep.addCell("DCBT");
       	signaturDep.addCell("DCC");
       	
       	
    	PdfPTable signaturComptable = new PdfPTable(new float[] { 1});
    	signaturComptable.setSpacingBefore(50f);
    	signaturComptable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
    	signaturComptable.addCell("Comptable");
      
     	PdfPTable signaturFinale = new PdfPTable(new float[] { 3, 3 });
     	signaturFinale.setSpacingBefore(250f);
     	signaturFinale.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
     	signaturFinale.getDefaultCell().setBorder(0);
     	Phrase p1 = new Phrase(" CAD\nBaba SIDI", fontSign);
     	Phrase p2 = new Phrase(" Assistante Financiére CAD\n\n OUMOULEMNINE BAHAM  ", fontSign);
     	
     	PdfPCell cell2 = new PdfPCell(p2);
     	cell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
     	cell2.setBorder(0);
     	PdfPCell cell1 = new PdfPCell(p1);
     	cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
     	cell1.setBorder(0);
     	signaturFinale.addCell(cell1);
     	signaturFinale.addCell(cell2);
       
             
       
           
           
            document.add(paragrapheDate);
        //    document.add(qr);
            document.add(paragrapheTitle);
          
            
           
            document.add(paragrapheP); 
            document.add(tableAgent);
            document.add(signaturFinale);
            document.newPage();
        	 }
           
          //  document.add(paragrapheSignature);
            document.close();

        } catch (DocumentException ex) {

            logger.error("Error occurred: {0}", ex);
        }
        catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return new ByteArrayInputStream(out.toByteArray());
    	
    }
    
public static ByteArrayInputStream cfReport(MissionViewer mission, List<EventEntity> events) {
    	
    	Document document = new Document(PageSize.A4, 36, 36, 90, 36);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        
        long diff=mission.getMission().getDate_fin().getTime()-mission.getMission().getDate_debut().getTime();
    	long nbJour = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS)+1;
        //System.out.println(map);
        try {
        	   PdfWriter writer = PdfWriter.getInstance(document, out);
               HeaderFooter event= new HeaderFooter(mission);
               writer.setPageEvent(event);
        	 document.open();
        	
        	String pattern = "MM-dd-yyyy";
        	SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        	String date = simpleDateFormat.format(new Date());
        	
        	Font fontDate = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

        	fontDate.setSize(10);
        	
        	Paragraph paragrapheDate =new Paragraph("Nouakchot le : "+date,fontDate);
        	paragrapheDate.setAlignment(Element.ALIGN_RIGHT);
        	paragrapheDate.setSpacingAfter(2f);
        	
        	
        	 Image qr= Image.getInstance(generateQRCodeImage("Mission "+mission.getMission().getId()),null);
         	qr.scaleToFit(100, 100);
         	qr.setAlignment(Element.ALIGN_CENTER);
        	
        	 Font fontTiltle = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
             fontTiltle.setSize(15);
             Paragraph paragrapheTitle =new Paragraph("Etapes de validation Mission : "+mission.getMission().getId(),fontDate);
             paragrapheTitle.setAlignment(Element.ALIGN_CENTER);
             paragrapheTitle.setSpacingAfter(10f);
             
            
             
             Paragraph paragrapheP =new Paragraph("Objet : "+mission.getMission().getTitre_mission(),fontDate);
             paragrapheP.setAlignment(Element.ALIGN_LEFT);
             paragrapheP.setSpacingAfter(10f);
             
             
             Paragraph paragrapheB =new Paragraph("Fiche budget : "+mission.getMission().getFichebudget(),fontDate);
             paragrapheB.setAlignment(Element.ALIGN_LEFT);
             paragrapheB.setSpacingAfter(10f);
             Paragraph paragraphejour =new Paragraph("Nombre de jour : "+nbJour,fontDate);
             paragraphejour.setAlignment(Element.ALIGN_LEFT);
             paragraphejour.setSpacingAfter(10f);
             
           
             
             Paragraph paragrapheSpace =new Paragraph("Signatures",fontTiltle);
             paragrapheSpace.setAlignment(Element.ALIGN_CENTER);
             paragrapheSpace.setSpacingAfter(200f);
             
             
             
             PdfPTable tableAgent = new PdfPTable(new float[] { 5, 5, 5 ,5});
       	  tableAgent.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
       	  tableAgent.addCell("Utilisateur");
                 tableAgent.addCell("Email");
                 tableAgent.addCell("Status");
                 
                 tableAgent.addCell("Date");
                 
       	  tableAgent.setHeaderRows(1);
       	  PdfPCell[] cells = tableAgent.getRow(0).getCells(); 
       	  for (int j=0;j<cells.length;j++){
       	     cells[j].setBackgroundColor(BaseColor.GRAY);
       	  }
       	  
       	
       	  
       	  for (EventEntity ev : events) {
       		 tableAgent.addCell(ev.getUsername());
             tableAgent.addCell(ev.getEmail());
             tableAgent.addCell(Status.getById(ev.getIdstatus()));
          
             tableAgent.addCell(ev.getDate().toString());
             
		}
       	  
       
       	PdfPTable signaturDep = new PdfPTable(new float[] { 2, 2, 2 });
       	signaturDep.setSpacingBefore(150f);
       	signaturDep.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
       	signaturDep.addCell("Chef Departement");
       	signaturDep.addCell("DCBT");
       	signaturDep.addCell("DCC");
       	
       	
    	PdfPTable signaturComptable = new PdfPTable(new float[] { 1});
    	signaturComptable.setSpacingBefore(50f);
    	signaturComptable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
    	signaturComptable.addCell("Comptable");
      
     	PdfPTable signaturFinale = new PdfPTable(new float[] { 3 });
     	signaturFinale.setSpacingBefore(200f);
     	signaturFinale.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
     	signaturFinale.getDefaultCell().setBorder(0);
     	Phrase p1 = new Phrase(" CCF ", fontTiltle);
     	//Phrase p2 = new Phrase(" Directeur Général ", fontTiltle);
     	
     //	PdfPCell cell2 = new PdfPCell(p2);
     	//cell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
     //	cell2.setBorder(0);
     	PdfPCell cell1 = new PdfPCell(p1);
     	cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
     	cell1.setBorder(0);
     	signaturFinale.addCell(cell1);
    // 	signaturFinale.addCell(cell2);
       
             
       
           
           
            document.add(paragrapheDate);
            //document.add(qr);
            document.add(paragrapheTitle);
          
            
           
            document.add(paragrapheP); 
            document.add(paragrapheB); 
           document.add(paragraphejour);
            document.add(tableAgent);
           document.add(signaturFinale);
          //  document.newPage();
        	
           
          //  document.add(paragrapheSignature);
            document.close();

        } catch (DocumentException ex) {

            logger.error("Error occurred: {0}", ex);
        }
        catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return new ByteArrayInputStream(out.toByteArray());
    	
    }
  
   
    
    public static BufferedImage generateQRCodeImage(String barcodeText) throws Exception {
    	ByteArrayOutputStream stream = QRCode.from(barcodeText)
          .withSize(100, 100)
          .stream();
        ByteArrayInputStream bis = new ByteArrayInputStream(stream.toByteArray());

        return ImageIO.read(bis);
    }
}