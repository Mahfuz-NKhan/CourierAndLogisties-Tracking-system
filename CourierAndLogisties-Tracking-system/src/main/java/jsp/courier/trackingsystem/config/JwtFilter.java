package jsp.courier.trackingsystem.config;


import java.io.IOException;

//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader =
                request.getHeader("Authorization");

        if (authorizationHeader != null
                && authorizationHeader.startsWith("Bearer ")) {

            String token =
                    authorizationHeader.substring(7);

            // Token validate karna yahan hoga
            // Token se username/user details nikalna hoga

            // Example:
            // UsernamePasswordAuthenticationToken authentication =
            //     new UsernamePasswordAuthenticationToken(
            //         username,
            //         null,
            //         authorities
            //     );

            // SecurityContextHolder.getContext()
            //         .setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }
}