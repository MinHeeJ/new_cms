package com.example.cms.operations.deployment;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class DeploymentService { public List<DeploymentRecord> list(){ return List.of(new DeploymentRecord("local-0.1.0","READY","로컬 preview 산출물")); } }
