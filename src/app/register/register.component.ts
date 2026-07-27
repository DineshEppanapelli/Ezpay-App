import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../user.service';
 

 
@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent implements OnInit {
 
  registerForm!: FormGroup;
 
  constructor(
    private fb: FormBuilder,
    private router: Router,
    private service: UserService
  ) {}

  message=""
  maxDob='';
  ngOnInit(): void {


  const today = new Date();


  const eighteenYearsAgo = new Date(

    today.getFullYear() - 18,

    today.getMonth(),

    today.getDate()

  );


  this.maxDob = eighteenYearsAgo.toISOString().split('T')[0];


  this.registerForm = this.fb.group({

    userName: ['', [Validators.required, Validators.pattern('^[a-zA-Z ]+$')]],


    userDOB: [

      '',

      [

        Validators.required,

        this.ageValidator(18)

      ]

    ],


    gender: ['', Validators.required],

    userEmail: ['', [Validators.required, Validators.email]],

    mobileNum: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],

    address: ['', Validators.required],


    userPassword: [

      '',

      [

        Validators.required,

        Validators.pattern('^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$')

      ]

    ],


    confirmPassword: ['', Validators.required],

    otp: ['']

  });


}

ageValidator(minAge: number) {

  return (control: any) => {


    if (!control.value) {

      return null;

    }


    const dob = new Date(control.value);

    const today = new Date();


    let age = today.getFullYear() - dob.getFullYear();


    const monthDiff = today.getMonth() - dob.getMonth();


    if (

      monthDiff < 0 ||

      (monthDiff === 0 && today.getDate() < dob.getDate())

    ) {

      age--;

    }


    return age >= minAge ? null : { underAge: true };

  };

}
 

 
 
 
  get f() {
    return this.registerForm.controls;
  }
 
  sendOtp() {
    if (this.registerForm.valid) {
 
      /* ✅ PASSWORD MATCH CHECK */
      if (this.f.userPassword.value !== this.f.confirmPassword.value) {
        alert("Passwords do not match");
        return;
      }

      this.service.registerUser(this.registerForm.value).subscribe(res => {
        if(res){
          alert("Otp Sent Sucessfully")
        }
        else{
          alert("Email already Exist")
        }
 
});

 
    } else {
      this.registerForm.markAllAsTouched();
    }
  }

  verifyOtp(){
    this.service.verifyRegistrationOtp(this.registerForm.value.userEmail, this.registerForm.value.otp).subscribe(res => {
      this.message = res;
      alert(this.message);
      this.router.navigate(['/login']);
  });
}
 

}
