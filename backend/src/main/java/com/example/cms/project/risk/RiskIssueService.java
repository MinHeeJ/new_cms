package com.example.cms.project.risk;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class RiskIssueService { public List<RiskIssue> list(){return List.of(new RiskIssue("risk-1","OPEN","RiskIssue"));} public RiskIssue save(){return new RiskIssue(UUID.randomUUID().toString(),"OPEN","RiskIssue");} }
