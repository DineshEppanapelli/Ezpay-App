import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../user.service';
 
@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
 
  loginForm!: FormGroup;
 
  constructor(private fb: FormBuilder, private router: Router,private userService:UserService) {}
  message="";
 
  ngOnInit(): void {
    this.loginForm = this.fb.group({
      email: ['',[Validators.required,Validators.pattern('^[a-zA-Z0-9@.]+$')]],
      password: ['',[Validators.required,Validators.pattern('^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$')]],
      otp: ['']
    });
  }
 
  sendOtp() {
 
  if (this.loginForm.valid) {
    this.userService.loginUser(this.loginForm.value).subscribe({ next: (res) => {this.message = res;
          if (res === "OTP sent Sucessfully") {
            alert(res);

          }else{
            alert(res);
          }
        },
        error: (err) => {
          console.log(err);
          alert("Server Error");
        }

      });
 
  } else {
 
    this.loginForm.markAllAsTouched();
 
  }
 
}
 
 
  verify() {
    if(this.loginForm.value.email==="admin123@gmail.com" && this.loginForm.value.password==="Raja33@#$"){
      this.router.navigate(["/admin-dashboard"])
      return;
    }
    const control = this.loginForm.get('email');
    const email = control ? control. value : null;
 
    this.userService.verifyLoginOtp(email, this.loginForm.value.otp).subscribe(res => {
      this.message = res;
      alert(this.message);
      if(this.message==="Verified Successfully"){
        sessionStorage.setItem('email', email); 
        this.router.navigate(['user-dashboard']);
      }
    });
  }
 
  goToRegister() {
    this.router.navigate(['/register']);
  }
 
  forgotPassword() {
    alert("Forgot Password clicked");
    this.router.navigate(['/forgot-password']);
    

  }
}
 