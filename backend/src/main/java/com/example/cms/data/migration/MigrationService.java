package com.example.cms.data.migration;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class MigrationService { public MigrationRecord request(){return new MigrationRecord(UUID.randomUUID().toString(),"REQUESTED","이관 요청");} public List<MigrationRecord> list(){return List.of(request());} }
