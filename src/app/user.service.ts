import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class UserService {


  /* AUTH APIs */

  baseUrl = 'http://localhost:8086/users';




  constructor(private http: HttpClient) {}


  loginUser(data: any) {

    return this.http.post(this.baseUrl + "/login", data, { responseType: 'text' });

  }


  registerUser(user: any) {

    return this.http.post(this.baseUrl + "/register", user);

  }


  verifyRegistrationOtp(email: string, otp: string) {

    return this.http.post(

      this.baseUrl + "/registrationVerify",

      { email: email, otp: otp },

      { responseType: 'text' }

    );

  }


  verifyLoginOtp(email: string, otp: string) {

    return this.http.post(

      this.baseUrl + "/loginVerify",

      { email: email, otp: otp },

      { responseType: 'text' }

    );

  }


  forgotPassword(email: string) {

    return this.http.post(

      this.baseUrl + "/forgotPassword",

      { email: email },

      { responseType: 'text' }

    );

  }


  verifyOtpAndResetPassword(email: string, otp: string, newPassword: string) {

    return this.http.post(

      this.baseUrl + "/verifyOtpAndResetPassword",

      { email: email, otp: otp, newPassword: newPassword },

      { responseType: 'text' }

    );

  }


  resendOtp(email: string) {

    return this.http.post(

      this.baseUrl + "/forgotPassword",

      { email: email },

      { responseType: 'text' }

    );

  }


  /*  DASHBOARD METHOD (FIXED) */

  getDashboard(email: string): Observable<any> {

    return this.http.get(`${this.baseUrl}/${email}`);

  }

  
}
 