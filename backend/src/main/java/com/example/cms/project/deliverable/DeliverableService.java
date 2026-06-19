package com.example.cms.project.deliverable;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class DeliverableService { public List<Deliverable> list(){return List.of(new Deliverable("deliverable-1","OPEN","Deliverable"));} public Deliverable save(){return new Deliverable(UUID.randomUUID().toString(),"OPEN","Deliverable");} }
