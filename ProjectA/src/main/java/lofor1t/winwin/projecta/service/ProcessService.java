package lofor1t.winwin.projecta.service;

import com.winwin.transform.api.TransformApi;
import com.winwin.transform.model.TransformRequest;
import com.winwin.transform.model.TransformResponse;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import lofor1t.winwin.projecta.entity.ProcessLogEntity;
import lofor1t.winwin.projecta.repository.ProcessLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.openapitools.model.ProcessRequest;
import org.openapitools.model.ProcessResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class ProcessService {

  private final ProcessLogRepository processLogRepository;
  private final TransformApi transformApi;

  public ProcessResponse process(ProcessRequest processRequest) {
    ProcessLogEntity saved =
        processLogRepository.save(
            ProcessLogEntity.builder()
                .inputText(processRequest.getText())
                .createdAt(LocalDateTime.now(ZoneOffset.UTC))
                .build());

    TransformRequest remoteRequest = new TransformRequest().text(processRequest.getText());
    ResponseEntity<TransformResponse> remoteResponse =
        transformApi.transformTextWithHttpInfo(remoteRequest);
    if (remoteResponse.getStatusCode().is4xxClientError()) {
      log.error("Client error from Transform service: {}", remoteResponse.getStatusCode());
    }
    saved.setResultCode(remoteResponse.getStatusCode().value());
    saved.setOutputText(
        remoteResponse.getBody() != null ? remoteResponse.getBody().getTransformedText() : null);
    processLogRepository.save(saved);
    return new ProcessResponse(remoteResponse.getBody().getTransformedText());
  }
}
