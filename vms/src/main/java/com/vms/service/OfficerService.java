package com.vms.service;

import com.vms.dto.CoimbinedStatDto;
import com.vms.dto.OfficerSignupDto;
import com.vms.dto.PolicyOfficerJPQLStatRespDto;
import com.vms.dto.PolicyOfficerStatRespDto;
import com.vms.enums.Role;
import com.vms.exception.ResourceNotFoundException;
import com.vms.model.Customer;
import com.vms.model.Officer;
import com.vms.model.User;
import com.vms.repository.ClaimRepository;
import com.vms.repository.CustomerRepository;
import com.vms.repository.OfficerRepository;
import com.vms.repository.PolicyRepository;
import com.vms.util.FileUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficerService {

    private final OfficerRepository officerRepository;
    private final PasswordEncoder passwordEncoder;
    private final CustomerRepository customerRepository;
    private final UserService userService;
    private final PolicyRepository policyRepository;
    private final ClaimRepository claimRepository;
    private final CustomerService customerService;

    @Value("${officer.password.temp}")
    private String officerTempPassword;

    private static final String UPLOAD_LOC="D://VmsReactApp//public//images";

    public Officer getByOfficerId(int officerId) {
        return officerRepository.findById(officerId).
        orElseThrow(()-> new ResourceNotFoundException("Invalid Officer ID"));
    }

    public Officer getByOfficername(String officeuserrname) {
        return officerRepository.findByUserUsername(officeuserrname);
    }


    public void add(OfficerSignupDto dto) {
        String username= dto.username();
        String designation=dto.designation();
        String password=officerTempPassword;

        String encodedpassword=passwordEncoder.encode(password);
        Role role=Role.OFFICER;
        User user=new User();
        user.setUsername(username);
        user.setPassword(encodedpassword);
        user.setRole(role);
        user=userService.save(user);

        Officer officer=new Officer();
        officer.setName(username);
        officer.setUser(user);
        officer.setDesignation(designation);
        officerRepository.save(officer);
    }

    public PolicyOfficerStatRespDto policyByOfficerStat() {

        List<PolicyOfficerJPQLStatRespDto> list=officerRepository.policyByOfficerStat();

        List<String> name=list
                .stream()
                .map(PolicyOfficerJPQLStatRespDto::officername)
                .toList();
        List<Long> numberofpolicy=list.
                stream()
                .map(PolicyOfficerJPQLStatRespDto::numberofpolicy)
                .toList();

        return new PolicyOfficerStatRespDto(
                "Officer Stat By Policy",
                name,
                numberofpolicy
        );

    }

    public void upload(String username, MultipartFile file) throws IOException {
        Customer customer=customerService.getByUsername(username);

        //validate
        FileUtility.validatefile(file);

        String filename=file.getOriginalFilename();

        Path pathname=Paths.get(UPLOAD_LOC);

        Path desitination=pathname.resolve(filename);

        Files.copy(file.getInputStream(),desitination, StandardCopyOption.REPLACE_EXISTING);

        customer.setIdpath(filename);

        customerRepository.save(customer);
    }

    public CoimbinedStatDto getAllData() {
        long policies=policyRepository.count();
        long officers=officerRepository.count();
       long customers=customerRepository.count();
        long claims=claimRepository.count();
        List<String> labels=List.of("All Policies","Total Officers","Total Customers","Total Claims");
        List<Long> counts=List.of(policies,officers,customers,claims);
        return new CoimbinedStatDto(
                labels,counts
        );
    }

    public void claimUpload( MultipartFile file) throws IOException {

        FileUtility.validatefile(file);

        String filename = file.getOriginalFilename();

        Path pathname = Paths.get(UPLOAD_LOC);
        Path destination = pathname.resolve(filename);

        Files.copy(
                file.getInputStream(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );
    }
}
