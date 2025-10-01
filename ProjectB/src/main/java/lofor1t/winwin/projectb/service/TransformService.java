package lofor1t.winwin.projectb.service;

import org.openapitools.model.TransformRequest;
import org.openapitools.model.TransformResponse;
import org.springframework.stereotype.Service;

@Service
public class TransformService {
  public TransformResponse transform(TransformRequest transformRequest) {
    String transformedText =
        new StringBuilder(transformRequest.getText()).reverse().toString().toUpperCase();

    return new TransformResponse().transformedText(transformedText);
  }
}
