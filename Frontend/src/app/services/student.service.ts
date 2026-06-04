import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';


const BASIC_URL = "http://localhost:8082/api";

@Injectable({
  providedIn: 'root'
})
export class StudentService {

  constructor(private client:HttpClient) { }

  getAllStudents():Observable<any>
  {
      return this.client.get(`${BASIC_URL}/students`);
  }

  deleteStudentById(id:number):Observable<any>
  {
    return this.client.delete(`${BASIC_URL}/student/${id}`);
  }

  addStudent(Student:any):Observable<any>
  {
    return this.client.post(`${BASIC_URL}/student`,Student);
  }
}
