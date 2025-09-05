import { bootstrapApplication } from '@angular/platform-browser';
import { AppComponent } from './app/app.component';
import { appConfig } from './app/app.config';
import { provideHttpClient, HTTP_INTERCEPTORS } from '@angular/common/http';
import { AuthInterceptor } from './app/interceptors/auth.interceptor';

bootstrapApplication(AppComponent, {
  ...appConfig, // mantém sua configuração existente
  providers: [
    ...(appConfig.providers || []), // preserva os providers já definidos no appConfig
    provideHttpClient(), // necessário para HttpClient
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true } // adiciona o interceptor
  ]
})
.catch((err) => console.error(err));
