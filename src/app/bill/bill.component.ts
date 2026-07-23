import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';

import { BillService } from '../bill.service';


@Component({

  selector: 'app-bill',

  templateUrl: './bill.component.html',

  styleUrls: ['./bill.component.css']

})

export class BillComponent implements OnInit {


  bills: any[] = [];


  editId: number | null = null;


  editDraft: any = {};


  showPinPopup = false;


  selectedBillId!: number;


  pin1 = '';

  pin2 = '';

  pin3 = '';

  pin4 = '';

  pin5 = '';

  pin6 = '';


  form = {

    billName: '',

    amount: '',

    dueDate: '',

    category: ''

  };


  categories: string[] = [

    'Utilities',

    'Shopping',

    'Rent',

    'Subscription',

    'Insurance',

    'Other'

  ];


  constructor(

    private billService: BillService,

    private router: Router

  ) { }


  ngOnInit(): void {


    this.loadBills();


  }


  loadBills(): void {


    const userId =

      sessionStorage.getItem('userId');


    if (!userId) {

      return;

    }


    this.billService

      .getBills(userId)

      .subscribe({


        next: (data: any) => {


          this.bills = data;


        },


        error: (err) => {


          console.error(err);


        }


      });


  }


  addBill(): void {


    const userId =

      sessionStorage.getItem('userId');


    if (!userId) {


      alert('Session Expired');


      return;


    }


    const bill = {


      userId: userId,


      billName: this.form.billName,


      category: this.form.category,


      amount: Number(this.form.amount),


      dueDate: this.form.dueDate


    };


    this.billService

      .addBill(bill)

      .subscribe({


        next: (response: any) => {


          alert(response);


          this.form = {


            billName: '',

            amount: '',

            dueDate: '',

            category: ''


          };


          this.loadBills();


        },


        error: (err) => {


          console.error(err);


        }


      });


  }


  openPinPopup(billId: number): void {


    this.selectedBillId = billId;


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


  verifyAndPayBill(): void {


    const pin = Number(


      this.pin1 +

      this.pin2 +

      this.pin3 +

      this.pin4 +

      this.pin5 +

      this.pin6


    );


    this.billService

      .payBill(

        this.selectedBillId,

        pin

      )

      .subscribe({


        next: (response: any) => {


          alert(response);


          this.closePinPopup();


          this.loadBills();


        },


        error: (err) => {


          console.error(err);


          alert(err.error);


        }


      });


  }


  moveToNext(event: any, nextInput: any): void {


    const value = event.target.value;


    event.target.value =

      value.replace(/[^0-9]/g, '');


    if (value.length === 1) {


      nextInput.focus();


    }


  }


  moveToPrevious(

    currentValue: string,

    previousInput: any

  ): void {


    if (!currentValue) {


      previousInput.focus();


    }


  }


  startEdit(bill: any): void {


    this.editId = bill.billId;


    this.editDraft = {


      billId: bill.billId,


      userId: bill.userId,


      billName: bill.billName,


      category: bill.category,


      amount: bill.amount,


      dueDate: bill.dueDate,


      status: bill.status


    };


  }


  saveEdit(billId: number): void {


    this.billService

      .updateBill(this.editDraft)

      .subscribe({


        next: (response: any) => {


          alert(response);


          this.editId = null;


          this.loadBills();


        },


        error: (err) => {


          console.error(err);


        }


      });


  }


  cancelEdit(): void {


    this.editId = null;


    this.editDraft = {};


  }


  get totalPending(): number {


    return this.bills

      .filter(


        bill =>


          bill.status &&

          bill.status.toUpperCase() === 'PENDING'


      )

      .reduce(


        (sum, bill) =>


          sum + Number(bill.amount),


        0


      );


  }


  get totalPaid(): number {


    return this.bills

      .filter(


        bill =>


          bill.status &&

          bill.status.toUpperCase() === 'PAID'


      )

      .reduce(


        (sum, bill) =>


          sum + Number(bill.amount),


        0


      );


  }


  get today(): string {


    return new Date()

      .toISOString()

      .split('T')[0];


  }


  logout(): void {


    sessionStorage.clear();


    this.router.navigate(['/login']);


  }


}
 