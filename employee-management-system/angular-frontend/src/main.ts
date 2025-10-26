import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig)
  .catch((err) => console.error(err));

// appConfig — an object that contains 
// providers for global app services, like the Router, HttpClient, animations, etc.
// look in app.config.ts file
