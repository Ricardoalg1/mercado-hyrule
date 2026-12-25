import {ApplicationConfig} from '@angular/core';
import {provideHttpClient,withInterceptors} from '@angular/common/http';
import {credencial} from './app';
export const appConfig:ApplicationConfig={providers:[provideHttpClient(withInterceptors([credencial]))]};
