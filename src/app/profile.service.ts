import { HttpClient } from '@angular/common/http';

import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';


@Injectable({

  providedIn: 'root'

})

export class ProfileService {


  constructor(private http: HttpClient) { }


  getProfile(email: string) {


    return this.http.get<any>(

      `http://localhost:8086/users/profile?email=${email}`

    );


  }


  updateProfile(data: any): Observable<string> {
    return this.http.put(
      `http://localhost:8086/users/update-profile`,
      data,
      {
        responseType: 'text'   
      }
 
    );
  }
 


}
 