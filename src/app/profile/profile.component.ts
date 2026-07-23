import { Component, OnInit } from '@angular/core';

import { ProfileService } from '../profile.service';

import { Router } from '@angular/router';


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

  constructor(

    private profileService: ProfileService,

    private router: Router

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
 