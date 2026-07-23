import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';

import { TransactionService } from '../transaction.service';


@Component({

  selector: 'app-payments',

  templateUrl: './payments.component.html',

  styleUrls: ['./payments.component.css']

})

export class PaymentsComponent implements OnInit {


  constructor(

    private router: Router,

    private transactionService: TransactionService

  ) { }


  selectedMethod = 'upi';

  showPinPopup = false;


paymentType = '';


pin1 = '';

pin2 = '';

pin3 = '';

pin4 = '';

pin5 = '';

pin6 = '';


 


  upiDetails = {

    upiId: '',

    amount: ''

  };


  bankDetails = {

    accountNumber: '',

    ifscCode: '',

    accountHolder: '',

    amount: ''

  };


  upiError = '';

  accountNumberError = '';

  ifscError = '';


  ngOnInit(): void {

  }

  moveToPrevious(currentValue: string, previousInput: any): void {


  if (!currentValue) {

    previousInput.focus();

  }


}
 
moveToNext(event: any, nextInput: any): void {


  const value = event.target.value;


  event.target.value = value.replace(/[^0-9]/g, '');


  if (value.length === 1) {

    nextInput.focus();

  }


}
 

  selectMethod(method: string): void {

    this.selectedMethod = method;

  }


  logout(): void {

    sessionStorage.clear();

    this.router.navigate(['/login']);

  }


  validateUpi(): void {


    const upiRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z]+$/;


    if (!this.upiDetails.upiId) {

      this.upiError = '';

      return;

    }


    this.upiError = upiRegex.test(this.upiDetails.upiId)

      ? ''

      : 'Invalid UPI ID';

  }


  validateAccountNumber(): void {


    const accountRegex = /^[0-9]{12}$/;


    if (!this.bankDetails.accountNumber) {

      this.accountNumberError = '';

      return;

    }


    this.accountNumberError = accountRegex.test(this.bankDetails.accountNumber)

      ? ''

      : 'Account Number must be 12 digits';

  }


  validateIfsc(): void {


    const ifscRegex = /^[A-Z]{4,}[A-Z0-9]{6,12}$/;


    if (!this.bankDetails.ifscCode) {

      this.ifscError = '';

      return;

    }


    this.ifscError = ifscRegex.test(this.bankDetails.ifscCode)

      ? ''

      : 'Invalid IFSC Code';

  }


  


  isUpiFormValid(): boolean {


    return (

      this.upiDetails.upiId.trim() !== '' &&

      this.upiError === '' &&

      Number(this.upiDetails.amount) > 0

    );

  }


  isBankFormValid(): boolean {


    return (

      this.bankDetails.accountNumber.trim() !== '' &&

      this.bankDetails.ifscCode.trim() !== '' &&

      this.accountNumberError === '' &&

      this.ifscError === '' &&

      Number(this.bankDetails.amount) > 0

    );

  }


  payWithUpi(): void {
    const pin=Number(this.pin1+this.pin2+this.pin3+this.pin4+this.pin5+this.pin6);


    const email = sessionStorage.getItem('email');


    if (!email) {

      alert('Session Expired');

      return;

    }


    this.transactionService

      .sendMoneyByUpi(

        email,

        this.upiDetails.upiId,

        Number(this.upiDetails.amount),
        pin

      )

      .subscribe({

        next: (response: any) => {


          alert(response);
          this.showPinPopup=false;


          this.upiDetails = {

            upiId: '',

            amount: ''

          };

          this.pin1 = '';
          this.pin2 = '';
          this.pin3 = '';
          this.pin4 = '';
          this.pin5 = '';
          this.pin6 = '';



        },

        error: (error) => {

          console.error(error);

          alert('UPI Payment Failed');

        }

      });

  }


  payByBankTransfer(): void {
    const pin=Number(this.pin1+this.pin2+this.pin3+this.pin4+this.pin5+this.pin6);


    const email = sessionStorage.getItem('email');


    if (!email) {

      alert('Session Expired');

      return;

    }
   console.log(email);
   console.log(Number(this.bankDetails.accountNumber));
   console.log(this.bankDetails.ifscCode);
   console.log(Number(this.bankDetails.amount));

    this.transactionService

      .sendMoneyByBankTransfer(

        email,

        Number(this.bankDetails.accountNumber),

        this.bankDetails.ifscCode,

        Number(this.bankDetails.amount),

        pin

        

      )

      

      .subscribe({

        next: (response: any) => {


          alert(response);

          this.showPinPopup=false;


          this.bankDetails = {

            accountNumber: '',

            ifscCode: '',

            accountHolder: '',

            amount: ''

          };

        },

        error: (error) => {

          console.error(error);

          alert('Bank Transfer Failed');

        }

      });

  }

  openUpiPinPopup(): void {


  this.paymentType = 'UPI';

  this.showPinPopup = true;


}

onAccountInput(): void {


  this.bankDetails.accountNumber =

    this.bankDetails.accountNumber.replace(/[^0-9]/g, '');


  this.validateAccountNumber();


}
 


openBankPinPopup(): void {


  this.paymentType = 'BANK';

  this.showPinPopup = true;


}


closePinPopup(): void {


  this.showPinPopup = false;


  this.pin1 = '';

  this.pin2 = '';

  this.pin3 = '';

  this.pin4 = '';

  this.pin5 = '';

  this.pin6 = '';


}
 

  

}
 