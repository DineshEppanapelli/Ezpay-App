import { Component, OnInit } from '@angular/core';

import { ProfileService } from '../profile.service';

import { Router } from '@angular/router';
import { BankAccountService } from '../bank-account.service';


@Component({

  selector: 'app-profile',

  templateUrl: './profile.component.html',

  styleUrls: ['./profile.component.css']

})

export class ProfileComponent implements OnInit {


  userId = '';

  userName = '';

  userEmail = '';

  mobileNum = '';

  gender = '';

  userDOB = '';

  address = '';


  profileImageUrl = 'assets/default-user.png';

  isEditMode = false;
  
  accountNumber: string = '';

ifscCode: string = '';

upiId: string = '';

showPinPopup = false;

showUpiPopup = false;


newPin: any = '';

newUpiId: string = '';

 
 

  constructor(

    private profileService: ProfileService,

    private router: Router,
    
    private bankAccountService:BankAccountService

  ) {}
  

  ngOnInit(): void {

    this.accountNumber =

    sessionStorage.getItem('accountNumber') || '';


  this.ifscCode =

    sessionStorage.getItem('ifscCode') || '';


  this.upiId =

    sessionStorage.getItem('upiId') || '';


    const email = sessionStorage.getItem('email') || '';


    /*  STEP 1: LOAD IMAGE FROM SESSION STORAGE FIRST */

    const storedImage = sessionStorage.getItem('profileImage');


    if (storedImage && storedImage !== 'null') {

      this.profileImageUrl = storedImage;

    } else {

      this.profileImageUrl = 'assets/default-user.png';

    }


    /*  STEP 2: CALL PROFILE API */

    this.profileService.getProfile(email)

      .subscribe({

        next: (res: any) => {


          if (!res) return;


          this.userId = res.userId || '';

          this.userName = res.userName || '';

          this.userEmail = res.userEmail || '';

          this.mobileNum = res.mobileNum || '';

          this.gender = res.gender || '';

          this.userDOB = res.userDOB || '';

          this.address = res.address || '';


          /*  STEP 3: UPDATE IMAGE FROM BACKEND IF AVAILABLE */

          if (res.profileImage && res.profileImage !== '') {


            const imageBase64 =

              'data:image/jpeg;base64,' + res.profileImage;


            this.profileImageUrl = imageBase64;


            /*  STEP 4: STORE UPDATED IMAGE IN SESSION */

            sessionStorage.setItem('profileImage', imageBase64);


          } else if (!storedImage) {


            /*  FINAL FALLBACK */

            this.profileImageUrl = 'assets/default-user.png';

          }


        },


        error: (err) => {

          console.error('Profile API Error:', err);


          /*  ENSURE UI DOES NOT BREAK */

          if (!this.profileImageUrl) {

            this.profileImageUrl = 'assets/default-user.png';

          }

        }


      });


  }


  enableEdit(): void {

    this.isEditMode = true;

  }

  openPinPopup(): void {

  this.showPinPopup = true;

}


closePinPopup(): void {

  this.showPinPopup = false;

  this.newPin = '';

}


openUpiPopup(): void {

  this.showUpiPopup = true;

  this.newUpiId = this.upiId;

}


closeUpiPopup(): void {

  this.showUpiPopup = false;

  this.newUpiId = '';

}

validatePinInput(): void {


  this.newPin = this.newPin

    .replace(/[^0-9]/g, '')

    .slice(0, 6);


}
 

savePin(): void {


  if (!/^\d{6}$/.test(this.newPin)) {


    alert('UPI PIN must contain exactly 6 digits');


    return;

  }


  const email =

    sessionStorage.getItem('email') || '';


  this.bankAccountService

    .updatePin(email, Number(this.newPin))

    .subscribe({


      next: (res: any) => {


        alert(res);


        this.newPin = '';


        this.closePinPopup();


      },


      error: () => {


        alert('Failed To Update PIN');


      }


    });

}
 

saveUpiId(): void {


  const email =

    sessionStorage.getItem('email') || '';


  if (!this.newUpiId) {

    alert('Enter UPI ID');

    return;

  }


  this.bankAccountService

    .updateUpiId(email, this.newUpiId)

    .subscribe({


      next: (res: any) => {


        alert(res);


        this.upiId = this.newUpiId;


        sessionStorage.setItem(

          'upiId',

          this.newUpiId

        );


        this.closeUpiPopup();


      },


      error: () => {


        alert('Failed To Update UPI ID');


      }


    });


}
 
 
 


  updateProfile(): void {


    const profile = {

      userEmail: this.userEmail,

      userName: this.userName,

      mobileNum: this.mobileNum,

      address: this.address

    };


    this.profileService.updateProfile(profile)

      .subscribe({

        next: () => {

          alert('Profile Updated Successfully');

          this.isEditMode = false;

        },

        error: (err) => {

          console.error('Update Failed:', err);

          alert('Profile update failed');

        }

      });


  }


  onImageError(event: any): void {

    event.target.src = 'assets/default-user.png';

  }


  logout(): void {

    sessionStorage.clear();

    this.router.navigate(['/login']);

  }


}
 