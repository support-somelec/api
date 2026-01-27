package com.missionmanager.System;
import java.io.IOException;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;

public class Test {
	

	
    

    public static void main(String[] args) throws IOException {
    	JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
    	 SimpleMailMessage msg = new SimpleMailMessage();
         msg.setTo("babacherif@somelec.mr");
         msg.setFrom("mission@somelec.mr");
         msg.setSubject("Paiement Mission Numéro ");
         msg.setText("Bonjour , \n\n Merci d'editer la piece de paiement  de la mission numéro  :  \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );

        // javaMailSender.send(msg);
	}
	
	
	private static String bidiReorder(String text)
    {
        try {
        Bidi bidi = new Bidi((new ArabicShaping(ArabicShaping.LETTERS_SHAPE)).shape(text), 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (ArabicShapingException ase3) {
        return text;
    }
}
}
