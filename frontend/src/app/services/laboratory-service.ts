import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Laboratory } from '../model/laboratory';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LaboratoryService {

  constructor(private http: HttpClient) {}

  private url: string = `${environment.HOST}/laboratories`;

  findAll(): Observable<Laboratory[]> {
    return this.http.get<Laboratory[]>(this.url);
  }

  findById(id: number): Observable<Laboratory> {
    return this.http.get<Laboratory>(`${this.url}/${id}`);
  }

  save(laboratory: Laboratory): Observable<Laboratory> {
    return this.http.post<Laboratory>(this.url, laboratory);
  }

  update(id: number, laboratory: Laboratory): Observable<Laboratory> {
    return this.http.put<Laboratory>(`${this.url}/${id}`, laboratory);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}