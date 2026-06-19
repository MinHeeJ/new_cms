package com.example.cms.project.requirement;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class RequirementTraceService { public List<RequirementTrace> list(){return List.of(new RequirementTrace("requirement-1","OPEN","RequirementTrace"));} public RequirementTrace save(){return new RequirementTrace(UUID.randomUUID().toString(),"OPEN","RequirementTrace");} }
