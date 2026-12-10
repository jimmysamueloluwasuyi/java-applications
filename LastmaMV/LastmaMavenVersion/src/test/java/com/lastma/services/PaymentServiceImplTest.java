package com.lastma.services;

import com.lastma.data.enums.VehicleType;
import com.lastma.data.enums.ViolationType;
import com.lastma.data.repositories.*;
import com.lastma.dtos.request.*;
import com.lastma.dtos.response.OfficerResponse;
import com.lastma.dtos.response.PaymentResponse;
import com.lastma.dtos.response.RegisterDriverResponse;
import com.lastma.dtos.response.TicketResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PaymentServiceImplTest {

    @Autowired
    private PaymentRepository paymentRepository;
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
    private PaymentService paymentService;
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
        paymentRepository.deleteAll();
        ticketRepository.deleteAll();
        vehicleRepository.deleteAll();
        offenceRepository.deleteAll();
        officerRepository.deleteAll();
        driverRepository.deleteAll();
    }

    @Test
    public void testThatWhenIMakePayment_TicketIsPaid() {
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

        MakePaymentRequest paymentRequest = new MakePaymentRequest();
        paymentRequest.setTicketId(ticket.getId());
        paymentRequest.setPaymentMethod("CARD");
        paymentRequest.setAmount(BigDecimal.valueOf(20000));

        PaymentResponse payment = paymentService.makePayment(paymentRequest);
        assertEquals(1, paymentRepository.count());
        assertNotNull(payment.getPaymentReference());
        assertEquals("PAID", ticketService.findTicketByNumber(ticket.getTicketNumber()).getStatus());
    }
}
