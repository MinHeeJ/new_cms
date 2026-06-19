package com.example.cms.attachment;
import com.example.cms.common.error.*; import org.springframework.stereotype.Service;
@Service public class AttachmentValidationService { public void validate(String filename, long size, String contentType){ if(filename==null||filename.isBlank()||filename.contains("..")) throw new BusinessException(ErrorCode.VALIDATION_ERROR,"파일명을 확인해 주세요."); if(size<=0) throw new BusinessException(ErrorCode.VALIDATION_ERROR,"빈 파일은 업로드할 수 없습니다."); if(size>10_485_760) throw new BusinessException(ErrorCode.VALIDATION_ERROR,"파일 크기가 허용 범위를 초과했습니다."); } }
