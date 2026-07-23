import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';

import { UserService } from '../user.service';

import { TransactionService } from '../transaction.service';


declare var require: any;


const html2canvas = require('html2canvas');

const jsPDF = require('jspdf');


@Component({

  selector: 'app-transactions',

  templateUrl: './transactions.component.html',

  styleUrls: ['./transactions.component.css']

})

export class TransactionsComponent implements OnInit {


  dashboard: any = {};


  transactions: any[] = [];


  filteredTransactions: any[] = [];


  selectedTransaction: any = null;


  showPopup = false;


  currentPage = 0;


  totalPages = 0;


  pageSize = 10;


  accountNumber!: number;


  email = '';


  transactionId = '';


  status = '';


  transactionType = '';


  paymentMethod = '';


  fromDate = '';


  toDate = '';

  maxDate='';


  constructor(

    private router: Router,

    private transactionService: TransactionService,

    private userService: UserService

  ) { }
   

  ngOnInit(): void {

    const today = new Date();
    this.maxDate =today.toISOString().split('T')[0];
 


    this.email =

      sessionStorage.getItem('email') || '';


    if (this.email) {

      this.loadDashboard();

    }


  }
  
  getPaymentMethod(tx: any): string {
  return tx.paymentMethod;

}


getStatus(tx: any): string {


  if (tx.status === 'SUCESS') {

    return 'SUCCESS';

  }


  return tx.status;

}
 

  // ==========================

  // LOAD DASHBOARD

  // ==========================


  loadDashboard(): void {


    this.userService

      .getDashboard(this.email)

      .subscribe(


        (response: any) => {


          this.dashboard = response;


          this.accountNumber =

            response.accountNumber;


          this.loadTransactions();


        },


        (error: any) => {


          console.error(

            'Dashboard Error',

            error

          );


        }


      );


  }


  // ==========================

  // LOAD TRANSACTIONS

  // ==========================


  loadTransactions(): void {


    this.transactionService

      .getTransactions(

        this.accountNumber,

        this.currentPage,

        this.pageSize

      )

      .subscribe(


        (response: any) => {


          this.transactions =

            response.content || [];


          this.filteredTransactions =

            [...this.transactions];


          this.totalPages =

            response.totalPages || 0;


        },


        (error: any) => {


          console.error(

            'Transaction Error',

            error

          );


        }


      );


  }


  // ==========================

// SEARCH FILTER

// ==========================


searchTransactions(): void {


  this.filteredTransactions = this.transactions.filter((tx: any) => {


    let transactionMatch = true;

    let statusMatch = true;

    let typeMatch = true;

    let paymentMatch = true;

    let fromMatch = true;

    let toMatch = true;


    if (this.transactionId) {


      transactionMatch =

        tx.transactionId &&

        tx.transactionId

          .toLowerCase()

          .indexOf(

            this.transactionId.toLowerCase()

          ) !== -1;


    }


    if (this.status) {


      statusMatch =

        (

          tx.status &&

          tx.status.toUpperCase() ===

          this.status.toUpperCase()

        )

        ||

        (

          tx.status === 'SUCESS' &&

          this.status === 'SUCCESS'

        );


    }


    if (this.transactionType) {


      typeMatch =

        tx.transactionType ===

        this.transactionType;


    }


    if (this.paymentMethod) {


      paymentMatch =

        tx.paymentMethod ===

        this.paymentMethod;


    }


    if (this.fromDate) {


      fromMatch =

        new Date(tx.paymentTime).getTime() >=

        new Date(this.fromDate).getTime();


    }


    if (this.toDate) {


      const endDate =

        new Date(this.toDate);


      endDate.setHours(

        23,

        59,

        59,

        999

      );


      toMatch =

        new Date(tx.paymentTime).getTime() <=

        endDate.getTime();


    }


    return (

      transactionMatch &&

      statusMatch &&

      typeMatch &&

      paymentMatch &&

      fromMatch &&

      toMatch

    );


  });


}
 
 


  // ==========================

  // RESET FILTERS

  // ==========================


  resetFilters(): void {


    this.transactionId = '';


    this.status = '';


    this.transactionType = '';


    this.paymentMethod = '';


    this.fromDate = '';


    this.toDate = '';


    this.filteredTransactions =

      [...this.transactions];


  }


  // ==========================

  // PAGINATION

  // ==========================


  previousPage(): void {


    if (this.currentPage > 0) {


      this.currentPage--;


      this.loadTransactions();


    }


  }


  nextPage(): void {


    if (

      this.currentPage <

      this.totalPages - 1

    ) {


      this.currentPage++;


      this.loadTransactions();


    }


  }


  // ==========================

  // VIEW TRANSACTION

  // ==========================


  viewTransaction(

    transaction: any

  ): void {


    this.selectedTransaction =

      transaction;


    this.showPopup = true;


  }


  // ==========================

  // CLOSE POPUP

  // ==========================


  closePopup(): void {


    this.showPopup = false;


    this.selectedTransaction = null;


  }


  // ==========================

  // DOWNLOAD RECEIPT

  // ==========================


  downloadReceipt(): void {


    const receipt =

      document.getElementById(

        'receipt'

      );


    if (!receipt) {


      return;


    }


    html2canvas(receipt)

      .then((canvas: any) => {


        const imgData =

          canvas.toDataURL(

            'image/png'

          );


        const pdf =

          new jsPDF();


        const imgWidth = 190;


        const imgHeight =

          (canvas.height *

            imgWidth) /

          canvas.width;


        pdf.addImage(

          imgData,

          'PNG',

          10,

          10,

          imgWidth,

          imgHeight

        );


        pdf.save(

          this.selectedTransaction

            .transactionId + '.pdf'

        );


      })

      .catch((error: any) => {


        console.error(

          'PDF Error',

          error

        );


      });


  }


  // ==========================

  // LOGOUT

  // ==========================


  logout(): void {


    sessionStorage.clear();


    this.router.navigate([

      '/login'

    ]);


  }


}
 