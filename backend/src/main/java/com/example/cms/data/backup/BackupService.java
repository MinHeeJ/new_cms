package com.example.cms.data.backup;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class BackupService { public BackupRecord request(){return new BackupRecord(UUID.randomUUID().toString(),"REQUESTED","수동 백업 요청");} public List<BackupRecord> list(){return List.of(request());} }
