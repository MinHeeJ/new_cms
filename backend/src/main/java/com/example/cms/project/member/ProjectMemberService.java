package com.example.cms.project.member;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class ProjectMemberService { public List<ProjectMember> list(){return List.of(new ProjectMember("member-1","OPEN","ProjectMember"));} public ProjectMember save(){return new ProjectMember(UUID.randomUUID().toString(),"OPEN","ProjectMember");} }
