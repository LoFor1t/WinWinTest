package lofor1t.winwin.projecta.config;

import com.winwin.transform.ApiClient;
import com.winwin.transform.api.TransformApi;
import com.winwin.transform.auth.ApiKeyAuth;
import com.winwin.transform.auth.Authentication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransformClientConfig {

  @Bean
  public ApiClient transformApiClient(
      RestTemplateBuilder builder,
      @Value("${transform.base-url}") String baseUrl,
      @Value("${transform.internal-token}") String token) {
    ApiClient client = new ApiClient(builder.build());
    client.setBasePath(baseUrl);
    Authentication auth = client.getAuthentication("InternalTokenAuth");
    if (auth instanceof ApiKeyAuth apiKeyAuth) {
      apiKeyAuth.setApiKey(token);
    } else {
      throw new IllegalStateException("InternalTokenAuth is not ApiKeyAuth");
    }
    return client;
  }

  @Bean
  public TransformApi transformApi(ApiClient transformApiClient) {
    return new TransformApi(transformApiClient);
  }
}
