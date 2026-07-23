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
 
  ngOnInit(): void {
   this.registerForm = this.fb.group({
  userName: ['', [Validators.required, Validators.pattern('^[a-zA-Z ]+$')]],
  userDOB: ['', Validators.required],
  gender: ['', Validators.required],
  userEmail: ['', [Validators.required, Validators.email]],
  mobileNum: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],
  address: ['', Validators.required],
  userPassword: ['',[Validators.required,Validators.pattern('^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$')]],  
  confirmPassword: ['', Validators.required],
  otp: ['']
});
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
