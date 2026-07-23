import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class AdminService {


  private apiUrl = 'http://localhost:8086/admin';


  constructor(private http: HttpClient) { }

getDashboardCounts(): Observable<any> {

  return this.http.get(

    this.apiUrl + '/dashboard'

  );

}


getAllUsers(): Observable<any> {

  return this.http.get(

    this.apiUrl + '/users'

  );

}


activateUser(userId: string): Observable<any> {

  return this.http.put(

    this.apiUrl + '/activate/' + userId,

    {}

  );

}


blockUser(userId: string): Observable<any> {

  return this.http.put(

    this.apiUrl + '/block/' + userId,

    {}

  );

}


addAmount(userId: string, amount: number): Observable<any> {

  return this.http.post(

    this.apiUrl +

    '/addAmount?userId=' +

    userId +

    '&amount=' +

    amount,

    {},

    { responseType: 'text' }

  );

}
 


}
 