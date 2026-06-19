package com.example.cms.operations.software;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class SoftwareComplianceService { public List<SoftwareComponent> licenses(){return List.of(new SoftwareComponent("react","APPROVED","MIT"));} public List<VulnerabilityRecord> vulnerabilities(){return List.of(new VulnerabilityRecord("baseline","OPEN","검토 대기"));} }
