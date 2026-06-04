import { Component } from '@angular/core';
import { StudentService } from '../services/student.service';
import { Form, FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-student-add',
  templateUrl: './student-add.component.html',
  styleUrl: './student-add.component.css'
})
export class StudentAddComponent {

  myForm!: FormGroup;

  constructor(private service:StudentService, private fb:FormBuilder) 
  {
      this.myForm = this.fb.group({
        name :[null , Validators.required],
        city :[null , Validators.required],
        marks :[null , Validators.required],
      });
  }

  addStudent(myForm:any)
  {
    
  }


}
