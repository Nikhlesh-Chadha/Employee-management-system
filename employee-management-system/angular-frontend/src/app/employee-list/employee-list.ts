import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Employee } from '../employee';
import { EmployeeService } from '../employee-service';
import { Observable } from 'rxjs';


@Component({
  selector: 'app-employee-list',
  standalone: true,
  imports: [CommonModule],   // required for @for and @if
  templateUrl: './employee-list.html',
  styleUrls: ['./employee-list.css']
})
export class EmployeeList implements OnInit {
  // Option 2: Use the definite assignment operator (!)

  // If you’ll assign it later (e.g., after fetching data):
  employees: Employee[]=[];

  employees$: Observable<any>
  constructor(private employeeService: EmployeeService){
    this.employees$ = this.employeeService.getEmployees();
  }
  
  
  ngOnInit(): void{
    
    this.employeeService.getEmployees().subscribe(data=>{
      console.log('Employee data received: ', data);
      this.employees= data;
    });
  }
}
