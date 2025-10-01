package lofor1t.winwin.projecta.controller;

import lofor1t.winwin.projecta.service.ProcessService;
import lombok.RequiredArgsConstructor;
import org.openapitools.api.ProcessApi;
import org.openapitools.model.ProcessRequest;
import org.openapitools.model.ProcessResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class ProcessController implements ProcessApi {

  private final ProcessService processService;

  @Override
  public ResponseEntity<ProcessResponse> processText(ProcessRequest processRequest) {
    return ResponseEntity.ok(processService.process(processRequest));
  }
}
