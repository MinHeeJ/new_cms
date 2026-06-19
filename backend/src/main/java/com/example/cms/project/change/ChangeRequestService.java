package com.example.cms.project.change;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class ChangeRequestService { public List<ChangeRequest> list(){return List.of(new ChangeRequest("change-1","OPEN","ChangeRequest"));} public ChangeRequest save(){return new ChangeRequest(UUID.randomUUID().toString(),"OPEN","ChangeRequest");} }
