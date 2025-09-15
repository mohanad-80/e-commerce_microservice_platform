import { HttpInterceptorFn } from "@angular/common/http";
import { inject } from "@angular/core";
import { OidcSecurityService } from "angular-auth-oidc-client";
import { take, switchMap } from "rxjs/operators";

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  console.log("interceptor running!!!");
  const authService = inject(OidcSecurityService);

  return authService.getAccessToken().pipe(
    take(1),
    switchMap(token => {
      console.log(token);
      if (token) {
        const headers = req.headers.set('Authorization', `Bearer ${token}`);
        const authReq = req.clone({ headers });
        return next(authReq);
      }
      return next(req);
    })
  );
};
