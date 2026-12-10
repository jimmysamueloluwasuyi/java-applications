package com.lastma.services;

import com.lastma.data.enums.VehicleType;
import com.lastma.data.enums.ViolationType;
import com.lastma.data.repositories.*;
import com.lastma.dtos.request.*;
import com.lastma.dtos.response.ChallengeResponse;
import com.lastma.dtos.response.OfficerResponse;
import com.lastma.dtos.response.RegisterDriverResponse;
import com.lastma.dtos.response.TicketResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ChallengeServiceImplTest {

    @Autowired
    private ChallengeRepository challengeRepository;
    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private OfficerRepository officerRepository;
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private OffenceRepository offenceRepository;

    @Autowired
    private ChallengeService challengeService;
    @Autowired
    private TicketService ticketService;
    @Autowired
    private DriverService driverService;
    @Autowired
    private OfficerService officerService;
    @Autowired
    private VehicleService vehicleService;
    @Autowired
    private OffenceService offenceService;

    @BeforeEach
    public void setup() {
        challengeRepository.deleteAll();
        ticketRepository.deleteAll();
        vehicleRepository.deleteAll();
        offenceRepository.deleteAll();
        officerRepository.deleteAll();
        driverRepository.deleteAll();
    }

    @Test
    public void testThatWhenISubmitAndApproveChallenge_TicketIsDismissed() {
        RegisterDriverRequest driverRequest = new RegisterDriverRequest();
        driverRequest.setFullName("New Driver");
        driverRequest.setEmail("d@email.com");
        driverRequest.setPhoneNumber("123456789");
        driverRequest.setPassword("12345");
        RegisterDriverResponse driver = driverService.registerDriver(driverRequest);

        RegisterOfficerRequest officerRequest = new RegisterOfficerRequest();
        officerRequest.setFullName("Officer Ade");
        officerRequest.setEmail("ade@lastma.com");
        officerRequest.setOfficerNumber("LST-001");
        officerRequest.setPhoneNumber("08012345678");
        officerRequest.setPassword("12345");
        OfficerResponse officer = officerService.registerOfficer(officerRequest);

        RegisterVehicleRequest vehicleRequest = new RegisterVehicleRequest();
        vehicleRequest.setMake("Toyota");
        vehicleRequest.setModel("Corolla");
        vehicleRequest.setYear("2020");
        vehicleRequest.setVehicleType(VehicleType.CAR);
        vehicleRequest.setDriverId(driver.getId());
        vehicleRequest.setPlateNumber("LSD-123AA");
        vehicleRequest.setColour("Black");
        vehicleRequest.setRegistrationNumber("REG-001");
        vehicleService.registerVehicle(vehicleRequest);

        CreateOffenceRequest offenceRequest = new CreateOffenceRequest();
        offenceRequest.setCode("OFF-001");
        offenceRequest.setName("Traffic Light Violation");
        offenceRequest.setPenaltyPoints(4);
        offenceRequest.setFirstOffenceFine(20000);
        offenceRequest.setSubsequentOffenceFine(30000);
        offenceRequest.setViolationType(ViolationType.TRAFFIC_LIGHT_VIOLATION);
        offenceService.createOffence(offenceRequest);

        IssueTicketRequest ticketRequest = new IssueTicketRequest();
        ticketRequest.setOffenceCode("OFF-001");
        ticketRequest.setVehicleRegistrationNumber("REG-001");
        ticketRequest.setIssuedByOfficerId(officer.getId());
        ticketRequest.setLocation("Ojota");
        TicketResponse ticket = ticketService.issueTicket(ticketRequest);

        SubmitChallengeRequest challengeRequest = new SubmitChallengeRequest();
        challengeRequest.setTicketId(ticket.getId());
        challengeRequest.setReason("Traffic light was not working");
        ChallengeResponse challenge = challengeService.submitChallenge(challengeRequest);
        assertEquals("PENDING", challenge.getStatus());

        ReviewChallengeRequest reviewRequest = new ReviewChallengeRequest();
        reviewRequest.setReviewedByOfficeId(officer.getId());
        reviewRequest.setStatus("APPROVED");
        reviewRequest.setDecisionNotes("Confirmed");
        ChallengeResponse reviewed = challengeService.reviewChallenge(challenge.getId(), reviewRequest);

        assertEquals("APPROVED", reviewed.getStatus());
        assertEquals("DISMISSED", ticketService.findTicketByNumber(ticket.getTicketNumber()).getStatus());
    }
}
