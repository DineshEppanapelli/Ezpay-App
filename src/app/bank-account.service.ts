import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class BankAccountService {


  baseUrl = 'http://localhost:8086/bank';


  constructor(private http: HttpClient) { }


  getUserHeader(email: string): Observable<any> {

    return this.http.get<any>(

      `${this.baseUrl}/user-header?email=${email}`

    );

  }


  createAccount(email: string, data: FormData) {

  return this.http.post(

    `${this.baseUrl}/createAccount?email=${email}`,

    data,

    { responseType: 'text' }

  );

}

updatePin(email: string, pin: number) {


  return this.http.post(

    `${this.baseUrl}/setPin?email=${email}&pin=${pin}`,

    {},

    { responseType: 'text' }

  );


}


updateUpiId(email: string, upiId: string) {


  return this.http.post(

    `${this.baseUrl}/updateUpiId?email=${email}&upiId=${upiId}`,

    {},

    { responseType: 'text' }

  );


}
 



}

 
 