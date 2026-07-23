import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../user.service';
 
@Component({
  selector: 'app-forgot-password',
  templateUrl: './forgot-password.component.html',
  styleUrls: ['./forgot-password.component.css']
})
export class ForgotPasswordComponent {
 
  forgotForm!: FormGroup;
 
  constructor(
    private fb: FormBuilder,
    private service: UserService,
    private router: Router
  ) {}
 
  ngOnInit(): void {
    this.forgotForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]]
    });
  }
 
  submit() {
 
    if (this.forgotForm.invalid) {
      this.forgotForm.markAllAsTouched();
      return;
    }
    const email = this.forgotForm.value.email;
    this.service.forgotPassword(email).subscribe({next: (res) => {
        alert(res);
        if(res==="OTP sent Successfully"){
          this.router.navigate(['/verify-otp'], {queryParams: { email: email }});
          
        }
      },
      error: (err) => {
        alert(err.error);
      }
 
    });
  }
 
}
 