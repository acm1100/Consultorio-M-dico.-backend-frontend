import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Family } from '../model/family';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class FamilyService {

  constructor(private http: HttpClient) {}

  private url: string = `${environment.HOST}/families`;

  findAll(): Observable<Family[]> {
    return this.http.get<Family[]>(this.url);
  }

  findById(id: number): Observable<Family> {
    return this.http.get<Family>(`${this.url}/${id}`);
  }

  save(family: Family): Observable<Family> {
    return this.http.post<Family>(this.url, family);
  }

  update(id: number, family: Family): Observable<Family> {
    return this.http.put<Family>(`${this.url}/${id}`, family);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}