import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class BillService {


  private baseUrl = 'http://localhost:8086/bill';


  constructor(private http: HttpClient) { }


  /**

   * Add Bill

   */

  addBill(bill: any): Observable<any> {


    return this.http.post(

      `${this.baseUrl}/add`,

      bill,

      {

        responseType: 'text'

      }

    );


  }


  /**

   * Get Bills By User Id

   */

  getBills(userId: string): Observable<any> {


    return this.http.get(

      `${this.baseUrl}/user/${userId}`

    );


  }


  /**

   * Pay Bill

   */

  payBill(

  billId: number,

  pin: number

): Observable<any> {


  return this.http.put(


    `${this.baseUrl}/pay/${billId}/${pin}`,


    {},


    {

      responseType: 'text'

    }


  );


}
 

  /**

   * Update Bill

   */

  updateBill(bill: any): Observable<any> {


    return this.http.put(

      `${this.baseUrl}/update`,

      bill,

      {

        responseType: 'text'

      }

    );


  }


  /**

   * Delete Bill

   */

  deleteBill(billId: number): Observable<any> {


    return this.http.delete(

      `${this.baseUrl}/delete/${billId}`,

      {

        responseType: 'text'

      }

    );


  }


  /**

   * Pending Bills

   */

  getPendingBills(userId: string): Observable<any> {


    return this.http.get(

      `${this.baseUrl}/pending/${userId}`

    );


  }


  /**

   * Paid Bills

   */

  getPaidBills(userId: string): Observable<any> {


    return this.http.get(

      `${this.baseUrl}/paid/${userId}`

    );


  }


  /**

   * Dashboard Summary

   */

  getBillDashboard(userId: string): Observable<any> {


    return this.http.get(

      `${this.baseUrl}/dashboard/${userId}`

    );


  }


}
 