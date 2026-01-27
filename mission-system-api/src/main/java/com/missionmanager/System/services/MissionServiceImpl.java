package com.missionmanager.System.services;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.missionmanager.System.entity.AgentEntity;
import com.missionmanager.System.entity.AgentMissionEntity;
import com.missionmanager.System.entity.EventEntity;
import com.missionmanager.System.entity.MissionEntity;
import com.missionmanager.System.entity.MissionValideEntity;
import com.missionmanager.System.entity.TarifEntity;
import com.missionmanager.System.entity.User;
import com.missionmanager.System.entity.VehiculeEntity;
import com.missionmanager.System.entity.VehiculeMissionEntity;
import com.missionmanager.System.model.Agent;
import com.missionmanager.System.model.AgentMission;
import com.missionmanager.System.model.Mission;
import com.missionmanager.System.model.MissionViewer;
import com.missionmanager.System.model.Status;
import com.missionmanager.System.model.Vehicule;
import com.missionmanager.System.repository.AgentMissionRepository;
import com.missionmanager.System.repository.AgentRepository;
import com.missionmanager.System.repository.EventRepository;
import com.missionmanager.System.repository.MissionRepository;
import com.missionmanager.System.repository.MissionValideRepository;
import com.missionmanager.System.repository.TarifRepository;
import com.missionmanager.System.repository.UserRepository;
import com.missionmanager.System.repository.VehiculeMissionRepository;
import com.missionmanager.System.repository.VehiculeRepository;

@Service
public class MissionServiceImpl implements MissionService {

	@Autowired
	private MissionRepository missionRepository;
	@Autowired
	private MissionValideRepository  missionValideRepository ;

	@Autowired
	private AgentMissionRepository agentMissionRepository;

	@Autowired
	private AgentRepository agentRepository;
	
	@Autowired
	private VehiculeMissionRepository vehiculeMissionRepository;
	
	@Autowired
	private VehiculeRepository vehiculeRepository;
	
	@Autowired
	TarifRepository tarifRepository;
	
	@Autowired
    private JavaMailSender javaMailSender;
	
	@Autowired
	UserRepository userRepository;
	@Autowired
	EventRepository eventRepository;

	@Override
	public boolean createMission(User user,Mission mission) {
		
		boolean error=false;
		 System.out.println("List idsAgent: "+mission.getList_agent());
		List<AgentMissionEntity> listMission = agentMissionRepository.findByIdagentIn(mission.getList_agent());
for(AgentMissionEntity agMission : listMission) {
	
	Optional<MissionEntity> oldMission = missionRepository.findById(agMission.getIdmission());
	if(oldMission.isPresent()&&!oldMission.isEmpty()) {
		if(oldMission.get().getDate_fin()!=null&&mission.getDate_debut()!=null) {
	if(oldMission.get().getDate_fin().after(mission.getDate_debut())&&oldMission.get().getStatus()!=11) {
		
		System.out.println("Old Mission : " + oldMission.get().getId() +" Date : " +oldMission.get().getDate_debut()+"/"+oldMission.get().getDate_fin());
		 error = true;
		 return error;
	}
		}
}
}
		MissionEntity missionEntity = new MissionEntity();
	
		
		missionEntity.setDate_debut(mission.getDate_debut());
		missionEntity.setDate_fin(mission.getDate_fin());
		missionEntity.setDirection(mission.getDirection());
		missionEntity.setExpression_besoin(mission.getExpression_besoin());
		missionEntity.setNb_vehicule(mission.getNb_vehicule());
		missionEntity.setPlan_action(mission.getPlan_action());
		missionEntity.setPriorite(mission.getPriorite());
		missionEntity.setTitre_mission(mission.getTitre_mission());
		missionEntity.setTrajet(mission.getTrajet());
		missionEntity.setUsercreation(user.getId());
		missionEntity.setDate_creation(new Date());
		missionEntity.setDate_maj(new Date());
		missionEntity.setMotif(mission.getMotif());

		if("ADMIN".equals(user.getRole())) {
		missionEntity.setStatus(2);
		
		}
		
		else {
			missionEntity.setStatus(1);
		}
		missionEntity.setUr(user.getUr());
		missionEntity.setUser_maj(user.getId().intValue());
		missionEntity = missionRepository.saveAndFlush(missionEntity);
		
		System.out.println("List Agents : " +mission.getList_agent().size());

		for (Integer idagentMission : mission.getList_agent()) {
			
			AgentMissionEntity agentMissionEntity = new AgentMissionEntity();
			

			agentMissionEntity.setIdagent(idagentMission);
			agentMissionEntity.setIdmission(missionEntity.getId());
			
			agentMissionRepository.save(agentMissionEntity);
		}
		
		mission.setId(missionEntity.getId());
		Optional<User> userValisation =null;
		if("ADMIN".equals(user.getRole())) {
		 userValisation = userRepository.findByRole("CT");
		}
		else {
			 userValisation = userRepository.findByRoleAndUr(user.getUr(), "ADMIN");
		}
		try {
			sendDemandeValidation(mission,userValisation.get());
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		EventEntity event = new EventEntity();
		
		event.setIdmission(missionEntity.getId());
		event.setIdstatus(missionEntity.getStatus());
		event.setEmail(user.getEmail());
		event.setUsername(user.getUsername());
		event.setRole(user.getRole());
		return error;
	}

	@Override
	public List<Mission> getAllMission(User user) {
		// TODO Auto-generated method stub
		List<Mission> listMission = new ArrayList<>();
		List<MissionEntity> listMissionEntity =  new ArrayList<>();
		if("USER".equals(user.getRole())) {
		 listMissionEntity = missionRepository.findByUsercreation(user.getId());
		}
		else
			if("ADMIN".equals(user.getRole())) {
				listMissionEntity = missionRepository.findByUr(user.getUr());
			}
		
			else
				if("DG".equals(user.getRole()))
					listMissionEntity=missionRepository.findByStatus(4,Sort.by(Sort.Direction.DESC,"id"));
				else
				listMissionEntity = missionRepository.findAll(Sort.by(Sort.Direction.DESC,"id"));
		
		
		for (MissionEntity ent : listMissionEntity) {
			
			Optional<User> userCreation = userRepository.findById(ent.getUsercreation());
			Mission m = new Mission();
			m.setValidation(false);
			m.setDate_debut(ent.getDate_debut());
			m.setDate_fin(ent.getDate_fin());
			m.setDirection(ent.getDirection());
			m.setExpression_besoin(ent.getExpression_besoin());
			m.setId(ent.getId());
			m.setNb_vehicule(ent.getNb_vehicule());
			m.setPlan_action(ent.getPlan_action());
			m.setPriorite(ent.getPriorite());
			m.setTitre_mission(ent.getTitre_mission());
			m.setTrajet(ent.getTrajet());
			m.setUser_creation((int)ent.getUsercreation());
			m.setDate_creation(ent.getDate_creation());
			m.setStatus(ent.getStatus());
			m.setDate_maj(ent.getDate_maj());
			m.setUr(ent.getUr());
			m.setUser_maj(ent.getUser_maj());
			if(1==m.getStatus()&& "ADMIN".equals(user.getRole())){
				m.setValidation(true);
				m.setAnnulation(true);
			}
			if(2==m.getStatus()&& "DMG".equals(user.getRole())){
				m.setValidation(true);
				m.setAnnulation(true);
			}
			
			if(3==m.getStatus()&& "DCGA".equals(user.getRole())){
				m.setValidation(true);
				m.setAnnulation(true);
			}
			
			
			
			if(4==m.getStatus()&&"DGA".equals(user.getRole())) {
				m.setValidation(true);
				m.setAnnulation(true);
			}
			
			if(5==m.getStatus()&&"DG".equals(user.getRole())) {
				m.setValidation(true);
				m.setAnnulation(true);
			}
			
			if(6==m.getStatus()&&"DFC".equals(user.getRole())) {
				m.setValidation(true);
				m.setAnnulation(true);
			}
			if(7==m.getStatus()&&"DRH".equals(user.getRole())) {
				m.setValidation(true);
				m.setAnnulation(true);
			}
			
			String lib="";
			if(1==m.getStatus()) {
				lib="Attente validation UR";
			}
			if(2==m.getStatus()) {
				lib="Attente validation Controle Technique";
			}
			if(3==m.getStatus()) {
				lib="Attente validation DGA";
			}
			if(4==m.getStatus()) {
				lib="Attente validation DG";
			}
			if(5==m.getStatus()) {
				lib="Attente validation DMG";
			}
			
			if(6==m.getStatus()) {
				lib="Attente validation DCGA";
			}
			
			if(7==m.getStatus()) {
				lib="Attente validation DFC";
			}
			
			if(8==m.getStatus()) {
				Date date_limite = new Date(124, 1, 27);
				
				if (m.getDate_creation().before(date_limite)) {
					lib="Attente validation Controle Financier";
				}
				else {
				lib="Attente validation Assistance Financiere CAD";
				}
			}
			
			if(9==m.getStatus()) {
				
             Date date_limite = new Date(124, 1, 27);
				
				if (m.getDate_creation().before(date_limite)) {
					lib="Mission Validée";
				}
				else {
				lib="Attente validation Controle Financier";
				}
				
			}
			
			if(10==m.getStatus()) {
				lib="Mission Validée";
			}
			
			if(11==m.getStatus()) {
				lib="Mission annulée";
			}
			if(userCreation.isPresent()&&!userCreation.isEmpty()) {
			m.setUser(userCreation.get().getUsername());
			}
			m.setLib_status(lib);
			
			listMission.add(m);
		}
		return listMission;
	}

	@Override
	public MissionViewer getMissionById(Long id,User user) {

		List<AgentMission> listAgentMission = new ArrayList<>();
		List<Agent> listAgent = new ArrayList<>();
		
		List<Vehicule> listVehicule = new ArrayList<>();

		Mission mission = new Mission();
		Optional<MissionEntity> missionEntity = missionRepository.findById(id);
		
User userCreation = userRepository.findById(missionEntity.get().getUsercreation()).get();
		mission.setDate_debut(missionEntity.get().getDate_debut());
		mission.setDate_fin(missionEntity.get().getDate_fin());
		mission.setDirection(missionEntity.get().getDirection());
		mission.setExpression_besoin(missionEntity.get().getExpression_besoin());
		mission.setId(missionEntity.get().getId());
		mission.setNb_vehicule(missionEntity.get().getNb_vehicule());
		mission.setPlan_action(missionEntity.get().getPlan_action());
		mission.setPriorite(missionEntity.get().getPriorite());
		mission.setTitre_mission(missionEntity.get().getTitre_mission());
		mission.setTrajet(missionEntity.get().getTrajet());
		mission.setUser_creation((int)missionEntity.get().getUsercreation());
		mission.setDate_creation(missionEntity.get().getDate_creation());
		mission.setStatus(missionEntity.get().getStatus());
		mission.setDate_maj(missionEntity.get().getDate_maj());
		mission.setUr(missionEntity.get().getUr());
		mission.setUser_maj(missionEntity.get().getUser_maj());
		mission.setFichebudget(missionEntity.get().getFichebudget());
		if(1==mission.getStatus()&& "ADMIN".equals(user.getRole())){
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		
		if(2==mission.getStatus()&& "CT".equals(user.getRole())){
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		
		if(3==mission.getStatus()&& "DGA".equals(user.getRole())){
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		
		if(4==mission.getStatus()&&"DG".equals(user.getRole())) {
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		
		if(5==mission.getStatus()&&"DMG".equals(user.getRole())) {
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		
	//	if(6==mission.getStatus()&&"DCGA".equals(user.getRole())) {
		//	mission.setValidation(true);
		//	mission.setAnnulation(true);
		//}
		//if(7==mission.getStatus()&&"DFC".equals(user.getRole())) {
		//	mission.setValidation(true);
			//mission.setAnnulation(true);
		//}
		if(8==mission.getStatus()&&"CF".equals(user.getRole())) {
			mission.setValidation(true);
			mission.setAnnulation(true);
		}
		if(9==mission.getStatus()&&"CCF".equals(user.getRole())) {
			mission.setValidation(true);
			mission.setAnnulation(true);
	      }
		
		mission.setMotif(missionEntity.get().getMotif());
		List<AgentMissionEntity> listAgentMissionEntity = agentMissionRepository
				.findByIdmission(missionEntity.get().getId());
		
		List<VehiculeMissionEntity> listVehiculeMissionEntity = vehiculeMissionRepository.findByIdmission(missionEntity.get().getId());
		
		for (Iterator iterator = listVehiculeMissionEntity.iterator(); iterator.hasNext();) {
			VehiculeMissionEntity vehiculeMissionEntity = (VehiculeMissionEntity) iterator.next();
			
			VehiculeEntity vehiculeEntity = vehiculeRepository.findById(vehiculeMissionEntity.getIdvehicule().longValue()).get();
			
			Vehicule vehicule = new  Vehicule();
			
			vehicule.setId(vehiculeEntity.getId());
			vehicule.setMatricule(vehiculeEntity.getMatricule());
			vehicule.setType(vehiculeEntity.getType());
			vehicule.setModel(vehiculeEntity.getModel());
			
			listVehicule.add(vehicule);
			
		}

		for (AgentMissionEntity a : listAgentMissionEntity) {
			AgentMission b = new AgentMission();
			b.setId_agent(a.getIdagent());
			b.setId_mission(a.getIdmission());
			listAgentMission.add(b);
		}

		
		MissionViewer missionViewer = new MissionViewer();
		
		SimpleDateFormat dt1 = new SimpleDateFormat("yyyy-MM-dd");
		if(mission.getDate_debut()!=null) {
		missionViewer.setF_date_debut(dt1.format(mission.getDate_debut()));
		}
		if(mission.getDate_fin()!=null) {
		missionViewer.setF_date_fin(dt1.format(mission.getDate_fin()));
		}
		
		LocalDate db = mission.getDate_debut().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate df = mission.getDate_fin().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		//System.out.println(dt1.format(date));
		long diff=mission.getDate_fin().getTime()-mission.getDate_debut().getTime();
    	long nbJour = ChronoUnit.DAYS.between(db, df)+1;
    	TarifEntity tarif =null;
    	Double total=Double.valueOf(0);
		for (AgentMission agentMission : listAgentMission) {
			
			 Optional<AgentEntity> agentEntity = agentRepository.findById(agentMission.getId_agent());
		
			 System.out.println("AGENT : "+agentMission.getId_agent());
			 Agent agent = new Agent();
			BeanUtils.copyProperties(agentEntity.get(), agent);
			System.out.println("Nombre de Jour :" + nbJour);
			
			
			
			if(nbJour<=5) {
				
			 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(1));
			 
			  Double montant = nbJour*tarif.getMontant()*0.7;
			  agent.setMontant(montant);
			  System.out.println("montant :" + montant);
			  total=total+montant;
			  
			}
			if(nbJour>5 && nbJour<=10) {
				 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(2));
				 
				 Double montant = nbJour*tarif.getMontant()*0.7;
				  agent.setMontant(montant);
				  System.out.println("montant :" + montant);
				  total=total+montant;
			}
			
			if(nbJour>10 && nbJour<=15) {
				 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(3));
				 
				 Double montant = (double) Math.round(nbJour*tarif.getMontant()*0.7);
				  agent.setMontant(montant);
				  System.out.println("montant :" + montant);
				  total=total+montant;
			}
			
			if( nbJour>15) {
				 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(4));
				 
				 Double montant =(double) Math.round( nbJour*tarif.getMontant()*0.7);
				  agent.setMontant(montant);
				  System.out.println("montant :" + montant);
				  total=total+montant;
			}
			
			listAgent.add(agent);
			
			
		}
		
		String lib="";
		if(1==mission.getStatus()) {
			lib="Attente validation UR";
		}
		if(2==mission.getStatus()) {
			lib="Attente validation Controle Technique";
		}
		if(3==mission.getStatus()) {
			lib="Attente validation Controle Financier";
		}
		if(4==mission.getStatus()) {
			lib="Attente validation DMG";
		}
		if(5==mission.getStatus()) {
			lib="Attente validation DCGA";
		}
		
		if(6==mission.getStatus()) {
			lib="Attente validation DGA";
		}
		
		if(6==mission.getStatus()) {
			lib="Attente validation DG";
		}
		
		if(7==mission.getStatus()) {
			lib="Attente validation DFC";
		}
		missionViewer.setMission(mission);
		missionViewer.setList_agent(listAgent);
		missionViewer.setList_vehicule(listVehicule);
		missionViewer.setTotalFrais(Integer.valueOf(total.intValue()));
		missionViewer.setUser(userCreation.getUsername());
		missionViewer.setLib_status(lib);
		return missionViewer;
	}

	@Override
	public Mission updateMission(Long id, Mission mission,List<Integer> vehicules, User user) {
		
		 MissionEntity missionEntity = missionRepository.findById(id).get();
		 
		 if( "ADMIN".equals(user.getRole())) {
				mission.setStatus(2);
				Optional<User> userValisation = userRepository.findByRole("CT");
				try {
					sendDemandeValidation(mission,userValisation.get());
				} catch (Exception e) {
					// TODO: handle exception
				}
				
			}
		if( "CT".equals(user.getRole())) {
			mission.setStatus(4);
			
			
			//Optional<User> userValisation = userRepository.findByRole("DGA");
			
		//	sendDemandeValidation(mission,userValisation.get());
         Optional<User> userValisation = userRepository.findByRole("DGA");
			try {
				sendDemandeValidation(mission,userValisation.get());
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		
		if( "DGA".equals(user.getRole())) {
			mission.setStatus(5);
			
			
			Optional<User> userValisation = userRepository.findByRole("DG");
			try {
				sendDemandeValidation(mission,userValisation.get());
			} catch (Exception e) {
				// TODO: handle exception
			}
			
			
			
		}
		
		if( "DG".equals(user.getRole())) {
			mission.setStatus(5);
			
			
			Optional<User> userValisation = userRepository.findByRole("DMG");
			Optional<User> userOrdre = userRepository.findByRole("CADO");
			try {
			sendDemandeOrdre(mission,userOrdre.get());
			sendDemandeValidation(mission,userValisation.get());
			}
			catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		if( "DMG".equals(user.getRole())) {
			Date date_limite = new Date(124, 1, 27);
			
			if (mission.getDate_creation().before(date_limite)) {
				mission.setStatus(6);
			}
			else {
			mission.setStatus(8);
			}
			
			for (Iterator iterator = vehicules.iterator(); iterator.hasNext();) {
				Integer idVehicule = (Integer) iterator.next();
				
				VehiculeMissionEntity v = new VehiculeMissionEntity();
				
				v.setIdmission(id);
				v.setIdvehicule(idVehicule);
				
				vehiculeMissionRepository.save(v);
				
			}
Optional<User> userValisation = userRepository.findByRole("CF");
			try {
				sendDemandeValidation(mission,userValisation.get());
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		if( "DCGA".equals(user.getRole())) {
			mission.setStatus(7);
Optional<User> userValisation = userRepository.findByRole("DGA");
			try {
				sendDemandeValidation(mission,userValisation.get());
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
//		if( "DGA".equals(user.getRole())) {
//			mission.setStatus(8);
//Optional<User> userValisation = userRepository.findByRole("DFC");
//			
//			sendDemandeValidation(mission,userValisation.get());
//		}
//		if( "DG".equals(user.getRole())) {
//			mission.setStatus(8);
//			
//Optional<User> userValisation = userRepository.findByRole("DFC");
//			
//			sendDemandeValidation(mission,userValisation.get());
//		}
		
		if( "DFC".equals(user.getRole())) {
			mission.setStatus(8);
			Optional<User> userValisation = userRepository.findByRole("CF");
			sendDemandeValidation(mission,userValisation.get());
			try {
			Optional<User> userPaiment = userRepository.findByRole("DFCP");
			
				sendDemandePaiment(mission,userPaiment.get());
			
			
			}
			catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		if( "CF".equals(user.getRole())) {
			mission.setStatus(9);
			
        Optional<User> userValisation = userRepository.findByRole("CCF");
			
        sendConfirmationPaiment(mission,userValisation.get());
			
		}
		
		if( "CCF".equals(user.getRole())) {
			mission.setStatus(10);
		}
		
		missionEntity.setStatus(mission.getStatus());
		
		missionEntity.setDate_maj(new Date());
		missionEntity.setUser_maj(user.getId().intValue());
		missionEntity.setFichebudget(mission.getFichebudget());
		missionRepository.save(missionEntity);
		EventEntity event = new EventEntity();
		
		event.setIdmission(missionEntity.getId());
		event.setIdstatus(missionEntity.getStatus());
		event.setEmail(user.getEmail());
		event.setUsername(user.getUsername());
		event.setRole(user.getRole());
		event.setDate(new Date());
		
		eventRepository.save(event);
		try {
			
			sendNotification(mission);
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		return mission;
	}

	@Override
	public Mission cancelMission(Long id, Mission mission,List<Integer> vehicules, User user) {
		
		 MissionEntity missionEntity = missionRepository.findById(id).get();

		
		missionEntity.setMotif(mission.getMotif());
		
		missionEntity.setStatus(11);
		
		missionEntity.setDate_maj(new Date());
		missionEntity.setUser_maj(user.getId().intValue());
		missionRepository.save(missionEntity);
		mission.setStatus(missionEntity.getStatus());
		sendNotification(mission);
EventEntity event = new EventEntity();
		
		event.setIdmission(missionEntity.getId());
		event.setIdstatus(missionEntity.getStatus());
		event.setEmail(user.getEmail());
		event.setUsername(user.getUsername());
		event.setRole(user.getRole());
		return mission;
	}

	public  void sendDemandeValidation(Mission mission , User user ) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(user.getEmail());
        msg.setFrom("mission@somelec.mr");
        msg.setSubject("Demande de validation Mission Numéro " +mission.getId());
        msg.setText("Bonjour , \n\n Merci de valider la mission numéro  : "+ mission.getId()+" \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );
        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			System.out.println("ERREUR MAIL");
			// TODO: handle exception
		}
       

    }
	
	public  void sendConfirmationPaiment(Mission mission , User user ) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(user.getEmail());
        msg.setFrom("mission@somelec.mr");
        msg.setSubject("Confirmation Paiement Mission Numéro " +mission.getId());
        msg.setText("Bonjour , \n\n Ce e-mail vous confirme le paiment de la mission  : "+ mission.getId()+" \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );
        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			System.out.println("ERREUR MAIL");
			// TODO: handle exception
		}
       

    }
	
	public  void sendDemandePaiment(Mission mission , User user ) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(user.getEmail());
        msg.setFrom("mission@somelec.mr");
        msg.setSubject("Paiement Mission Numéro " +mission.getId());
        msg.setText("Bonjour , \n\n Merci d'editer la piece de paiement  de la mission numéro  : "+ mission.getId()+" \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );

        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			System.out.println("ERREUR MAIL");
			// TODO: handle exception
		}

    }
	
	public  void sendDemandeOrdre(Mission mission , User user ) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(user.getEmail());
        msg.setFrom("mission@somelec.mr");
        msg.setSubject("Ordre Mission Numéro " +mission.getId());
        msg.setText("Bonjour , \n\n Merci d'editer l'ordre  de la mission numéro  : "+ mission.getId()+" \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );

        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			System.out.println("ERREUR MAIL");
			// TODO: handle exception
		}

    }

	public  void sendNotification(Mission mission ) {
		Optional<User> userCreation = userRepository.findById(Long.valueOf(mission.getUser_creation()));
		String emailUser = userCreation.get().getEmail();
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(emailUser);
        msg.setFrom("mission@somelec.mr");

        msg.setSubject("Notification Validation mission");
        msg.setText("Bonjour , \n Votre mission numéro :"+mission.getId() +" est passée au status " +Status.getById(mission.getStatus())+"\n\n\n Gestion Mission\nDISI");

        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			System.out.println("ERREUR MAIL");
			// TODO: handle exception
		}

    }

	@Override
	public List<EventEntity> getMissionEvents(Mission mission) {
		
		List<EventEntity> events = eventRepository.findByIdmission(mission.getId());
		return events;
	}

	@Override
	public List<MissionViewer> getAllValidated() {
		List<MissionEntity> validatedMission = missionRepository.findAll();
		
		List<MissionValideEntity>	missionSent=missionValideRepository.findAll();
		List<Long> missionIds = missionSent.stream()
                .map(MissionValideEntity::getId)
                .collect(Collectors.toList());
		Double totalMissionValide = Double.valueOf(0);
		User userCreation =null;
		List<MissionViewer> listMission= new ArrayList<MissionViewer>();
		
		for (MissionEntity missionEntity : validatedMission) {
			
			
			
			LocalDate localDate = missionEntity.getDate_creation().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate st = LocalDate.of(2023, 9, 15);
			LocalDate end = LocalDate.of(2023, 10, 15);
			//&& localDate.isAfter(st)&& localDate.isBefore(end)
			boolean flag=false;
			 Date date_limite = new Date(124, 1, 27);
			 if (missionEntity.getDate_creation().before(date_limite)&&9==missionEntity.getStatus()) {
				 flag=true;
			 }
			 else {
				 if(10==missionEntity.getStatus()) {
					 flag=true;
				 }
			 }
			if(flag && !missionIds.contains(missionEntity.getId())  ) {
			Mission mission = new Mission();
			List<AgentMission> listAgentMission = new ArrayList<>();
			List<Agent> listAgent = new ArrayList<>();
			Optional<User> usr = userRepository.findById(missionEntity.getUsercreation());
			if(!usr.isEmpty()&&usr.isPresent()) {
			 userCreation = usr.get();
			}
			mission.setDate_debut(missionEntity.getDate_debut());
			mission.setDate_fin(missionEntity.getDate_fin());
			mission.setDirection(missionEntity.getDirection());
			mission.setExpression_besoin(missionEntity.getExpression_besoin());
			mission.setId(missionEntity.getId());
			mission.setNb_vehicule(missionEntity.getNb_vehicule());
			mission.setPlan_action(missionEntity.getPlan_action());
			mission.setPriorite(missionEntity.getPriorite());
			mission.setTitre_mission(missionEntity.getTitre_mission());
			mission.setTrajet(missionEntity.getTrajet());
			mission.setUser_creation((int)missionEntity.getUsercreation());
			mission.setDate_creation(missionEntity.getDate_creation());
			mission.setStatus(missionEntity.getStatus());
			mission.setDate_maj(missionEntity.getDate_maj());
			mission.setUr(missionEntity.getUr());
			mission.setUser_maj(missionEntity.getUser_maj());
			mission.setFichebudget(missionEntity.getFichebudget());
			
			
			mission.setMotif(missionEntity.getMotif());
			List<AgentMissionEntity> listAgentMissionEntity = agentMissionRepository
					.findByIdmission(missionEntity.getId());
			
			List<VehiculeMissionEntity> listVehiculeMissionEntity = vehiculeMissionRepository.findByIdmission(missionEntity.getId());
			
			

			for (AgentMissionEntity a : listAgentMissionEntity) {
				AgentMission b = new AgentMission();
				b.setId_agent(a.getIdagent());
				b.setId_mission(a.getIdmission());
				listAgentMission.add(b);
			}

			
			MissionViewer missionViewer = new MissionViewer();
			
			SimpleDateFormat dt1 = new SimpleDateFormat("yyyy-MM-dd");
			if(mission.getDate_debut()!=null) {
			missionViewer.setF_date_debut(dt1.format(mission.getDate_debut()));
			}
			if(mission.getDate_fin()!=null) {
			missionViewer.setF_date_fin(dt1.format(mission.getDate_fin()));
			}
			//System.out.println(dt1.format(date));
			long diff=mission.getDate_fin().getTime()-mission.getDate_debut().getTime();
	    	long nbJour = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS)+1;
	    	TarifEntity tarif =null;
	    	Double total=Double.valueOf(0);
			for (AgentMission agentMission : listAgentMission) {
				
				 Optional<AgentEntity> agentEntity = agentRepository.findById(agentMission.getId_agent());
				 if(!agentEntity.isEmpty()&&agentEntity.isPresent()) {
				 System.out.println("AGENT : "+agentMission.getId_agent());
				 Agent agent = new Agent();
				
				BeanUtils.copyProperties(agentEntity.get(), agent);
				if (agent.getNum_identite() == null || agent.getNum_identite().isEmpty()) {
					if (agent.getMatricule() != null)
					agent.setNum_identite(agent.getMatricule().toString());
				}
				System.out.println("Nombre de Jour :" + nbJour);
				
				
				
				if(nbJour<=5) {
					
				 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(1));
				 
				  Double montant = nbJour*tarif.getMontant()*0.3;
				  agent.setMontant(montant);
				  System.out.println("montant :" + montant);
				  total=total+montant;
				  
				}
				if(nbJour>5 && nbJour<=10) {
					 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(2));
					 
					 Double montant = nbJour*tarif.getMontant()*0.3;
					  agent.setMontant(montant);
					  System.out.println("montant :" + montant);
					  total=total+montant;
				}
				
				if(nbJour>10 && nbJour<=15) {
					 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(3));
					 
					 Double montant = nbJour*tarif.getMontant()*0.3;
					  agent.setMontant(montant);
					  System.out.println("montant :" + montant);
					  total=total+montant;
				}
				
				if( nbJour>15) {
					 tarif = tarifRepository.findByBaremAndTarif(Long.valueOf(agent.getBarem().longValue()), Long.valueOf(4));
					 
					 Double montant = nbJour*tarif.getMontant()*0.3;
					  agent.setMontant(montant);
					  System.out.println("montant :" + montant);
					  total=total+montant;
				}
				
				listAgent.add(agent);
				 }
				
			}
			
			String lib="";
			if(1==mission.getStatus()) {
				lib="Attente validation UR";
			}
			if(2==mission.getStatus()) {
				lib="Attente validation Controle Technique";
			}
			if(3==mission.getStatus()) {
				lib="Attente validation Controle Financier";
			}
			if(4==mission.getStatus()) {
				lib="Attente validation DMG";
			}
			if(5==mission.getStatus()) {
				lib="Attente validation DCGA";
			}
			
			if(6==mission.getStatus()) {
				lib="Attente validation DGA";
			}
			
			if(6==mission.getStatus()) {
				lib="Attente validation DG";
			}
			
			if(7==mission.getStatus()) {
				lib="Attente validation DFC";
			}
			missionViewer.setMission(mission);
	     	missionViewer.setList_agent(listAgent);
			//missionViewer.setList_vehicule(listVehicule);
			missionViewer.setTotalFrais(Integer.valueOf(total.intValue()));
			if(userCreation!=null) {
			missionViewer.setUser(userCreation.getUsername());
			}
			missionViewer.setLib_status(lib);
			listMission.add(missionViewer);
			totalMissionValide=totalMissionValide+total;
			}
		}
		
		System.out.print("Total Frais Mission : "+totalMissionValide);
		return listMission;
	}

	@Override
	public void sendnotif(int status) {
		System.out.println("Send Notif");
		List<MissionEntity> scope = missionRepository.findByStatus(status);
		StringBuilder st = new StringBuilder();
		
		st.append("\n");
		
		for (Iterator iterator = scope.iterator(); iterator.hasNext();) {
			MissionEntity missionEntity = (MissionEntity) iterator.next();
			st.append(missionEntity.getId());
			st.append("\n");
		}
		SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo("dgsomelec@somelec.mr");
        msg.setCc("babacherif@somelec.mr");
        msg.setFrom("mission@somelec.mr");
        msg.setSubject("Liste mission en attente de validation");
        msg.setText("Bonjour , \n\n liste des  missions en attentes de validation  : \n"+ st+" \n\nsur le portail http://10.23.0.2:3000/#  \n\n\nGestion Mission\nDISI" );
        try {
			
			 javaMailSender.send(msg);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.toString());
			// TODO: handle exception
		}
		
	}
	
	
}