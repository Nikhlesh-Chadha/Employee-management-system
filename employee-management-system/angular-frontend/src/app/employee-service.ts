import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Employee } from './employee';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  private baseUrl = "http://localhost:8080/api/employees";   // Spring Boot endpoint

  constructor(private http: HttpClient){}

  getEmployees(): Observable<Employee[]> {
    console.log("Service calling: api....")
    return this.http.get<Employee[]>(this.baseUrl);
  }
}
