import { Component } from '@angular/core';
import { StudentService } from '../services/student.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-student-list',
  templateUrl: './student-list.component.html',
  styleUrl: './student-list.component.css'
})
export class StudentListComponent {

  studentDetails:any[]=[];

  constructor(private service:StudentService,private router:Router) {}

  ngOnInit()
  {
    this.service.getAllStudents().subscribe((res)=>{
      console.log(res);
      this.studentDetails = res;
    });
  }

  deleteStudent(id:number)
  {
    console.log(id);
    this.service.deleteStudentById(id).subscribe((res)=>{
      this.studentDetails = this.studentDetails.filter(item => item.id != id);
    })
  }

}
