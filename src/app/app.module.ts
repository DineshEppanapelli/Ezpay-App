import { BrowserModule } from '@angular/platform-browser';

import { NgModule } from '@angular/core';


import { BrowserAnimationsModule } from '@angular/platform-browser/animations';

import { MatIconModule } from '@angular/material/icon';


import { AppRoutingModule } from './app-routing.module';

import { AppComponent } from './app.component';

import { LoginComponent } from './login/login.component';

import { RegisterComponent } from './register/register.component';

import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { HttpClientModule } from '@angular/common/http';


import { VerifyOtpComponent } from './verify-otp/verify-otp.component';

import { AdminDashboardComponent } from './admin-dashboard/admin-dashboard.component';

import { UserDashboardComponent } from './user-dashboard/user-dashboard.component';

import { ForgotPasswordComponent } from './forgot-password/forgot-password.component';

import { PaymentsComponent } from './payments/payments.component';

import { TransactionsComponent } from './transactions/transactions.component';

import { ProfileComponent } from './profile/profile.component';
import { AdminTransactionsComponent } from './admin-transactions/admin-transactions.component';
import { BillComponent } from './bill/bill.component';


@NgModule({

  declarations: [

    AppComponent,

    LoginComponent,

    RegisterComponent,

    VerifyOtpComponent,

    AdminDashboardComponent,

    UserDashboardComponent,

    ForgotPasswordComponent,

    PaymentsComponent,

    TransactionsComponent,

    ProfileComponent,

    AdminTransactionsComponent,

    BillComponent

  ],

  imports: [

    BrowserModule,

    BrowserAnimationsModule,

    MatIconModule,

    AppRoutingModule,

    FormsModule,

    ReactiveFormsModule,

    HttpClientModule

  ],

  providers: [],

  bootstrap: [AppComponent]

})

export class AppModule { }
 