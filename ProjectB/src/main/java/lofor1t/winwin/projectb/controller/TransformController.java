package lofor1t.winwin.projectb.controller;

import lofor1t.winwin.projectb.service.TransformService;
import lombok.RequiredArgsConstructor;
import org.openapitools.api.TransformApi;
import org.openapitools.model.TransformRequest;
import org.openapitools.model.TransformResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class TransformController implements TransformApi {

  private final TransformService transformService;

  @Override
  public ResponseEntity<TransformResponse> transformText(TransformRequest transformRequest) {
    return ResponseEntity.ok(transformService.transform(transformRequest));
  }
}
