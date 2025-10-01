package lofor1t.winwin.projectb.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.openapitools.api.TransformApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class InternalTokenFilter extends OncePerRequestFilter {

  private static final String HEADER_NAME = "X-Internal-Token";

  private final String expectedToken;

  public InternalTokenFilter(@Value("${internal.token}") String expectedToken) {
    this.expectedToken = expectedToken;
  }

  @Override
  protected void doFilterInternal(
      HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {
    String providedToken = request.getHeader(HEADER_NAME);
    if (providedToken == null || !providedToken.equals(expectedToken)) {
      response.sendError(HttpStatus.FORBIDDEN.value(), HttpStatus.FORBIDDEN.getReasonPhrase());
      return;
    }

    filterChain.doFilter(request, response);
  }

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    String pathWithinApplication =
        request.getRequestURI().substring(request.getContextPath().length());
    return !TransformApi.PATH_TRANSFORM_TEXT.equals(pathWithinApplication);
  }
}
