import { HttpClient } from '@angular/common/http';

import { Injectable } from '@angular/core';

import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class TransactionService {


  private apiUrl = 'http://localhost:8086/transaction';


  constructor(private http: HttpClient) {}


  getTransactions(

    accountNumber: number,

    page: number,

    size: number

  ): Observable<any> {


    return this.http.get(

      `${this.apiUrl}/history/${accountNumber}?page=${page}&size=${size}`

    );


  }

   
  sendMoneyByUpi(

  email: string,

  upiId: string,

  amount: number,

  pin: number

): Observable<any> {


  return this.http.post(


    `${this.apiUrl}/sendMoneyByUpi?email=${email}&upiId=${upiId}&amount=${amount}&pin=${pin}`,


    {},


    { responseType: 'text' }


  );


}
 


  sendMoneyByBankTransfer(

  email: string,

  accountNum: number,

  ifscCode: string,

  amount: number,

  pin: number

): Observable<any> {


  return this.http.post(


`${this.apiUrl}/sendMoneyByBankTransfer?email=${email}&accountNum=${accountNum}&ifscCode=${ifscCode}&amount=${amount}&pin=${pin}`,


    {},


    { responseType: 'text' }


  );


}
 

  getAllTransactions(

page: number,

size: number

): Observable<any>{


  return this.http.get<any>(

    this.apiUrl +

    '/admin/transactions?page=' +

    page +

    '&size=' +

    size

  );

}
 

 
 

}
 