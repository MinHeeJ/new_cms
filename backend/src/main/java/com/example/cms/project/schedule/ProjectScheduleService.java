package com.example.cms.project.schedule;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class ProjectScheduleService { public List<ProjectSchedule> list(){return List.of(new ProjectSchedule("schedule-1","OPEN","ProjectSchedule"));} public ProjectSchedule save(){return new ProjectSchedule(UUID.randomUUID().toString(),"OPEN","ProjectSchedule");} }
