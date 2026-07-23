import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';

import { TransactionService } from '../transaction.service';


declare var require: any;


const html2canvas = require('html2canvas');

const jsPDF = require('jspdf');


@Component({

  selector: 'app-admin-transactions',

  templateUrl: './admin-transactions.component.html',

  styleUrls: ['./admin-transactions.component.css']

})

export class AdminTransactionsComponent implements OnInit {


  sidebarOpen = true;


  transactions: any[] = [];

  filteredTransactions: any[] = [];


  selectedTransaction: any = null;

  showPopup = false;


  currentPage = 0;

  totalPages = 0;

  pageSize = 10;


  transactionId = '';

  userId = '';

  status = '';

  paymentMethod = '';

  fromDate = '';

  toDate = '';

  maxDate = '';


  totalTransactions = 0;

  successTransactions = 0;

  failedTransactions = 0;

  totalAmount = 0;

  successfulAmount = 0;

failedAmount = 0;
 


  constructor(

    private router: Router,

    private transactionService: TransactionService

  ) { }


  ngOnInit(): void {


    const today = new Date();


    this.maxDate =

      today.toISOString().split('T')[0];


    this.loadTransactions();

  }


  // ==========================

  // LOAD ALL TRANSACTIONS

  // ==========================


  loadTransactions(): void {


    this.transactionService

      .getAllTransactions(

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


          this.calculateSummaryCards();


        },


        (error: any) => {


          console.error(

            'Transaction Load Error',

            error

          );


        }


      );


  }


  // ==========================

  // SUMMARY CARDS

  // ==========================


  calculateSummaryCards(): void {


    this.totalTransactions =

      this.transactions.length;


    this.successTransactions =

      this.transactions.filter(

        tx =>

          tx.status === 'SUCCESS' ||

          tx.status === 'SUCESS'

      ).length;


    this.failedTransactions =

      this.transactions.filter(

        tx =>

          tx.status === 'FAILED'

      ).length;


    this.successfulAmount =

  this.transactions

    .filter(tx =>

      tx.status === 'SUCCESS' ||

      tx.status === 'SUCESS'

    )

    .reduce(

      (sum, tx) => sum + tx.amount,

      0

    );


this.failedAmount =

  this.transactions

    .filter(tx =>

      tx.status === 'FAILED'

    )

    .reduce(

      (sum, tx) => sum + tx.amount,

      0

    );
 


  }


  // ==========================

  // STATUS FORMATTER

  // ==========================


  getStatus(tx: any): string {


    if (tx.status === 'SUCESS') {


      return 'SUCCESS';


    }


    return tx.status;


  }


  // ==========================

  // SEARCH FILTER

  // ==========================


  searchTransactions(): void {


    this.filteredTransactions =

      this.transactions.filter(

        (tx: any) => {


          let transactionMatch = true;

          let userMatch = true;

          let statusMatch = true;

          let paymentMatch = true;

          let fromMatch = true;

          let toMatch = true;


          // Transaction ID


          if (this.transactionId) {


            transactionMatch =


              tx.transactionId &&


              tx.transactionId

                .toLowerCase()

                .includes(

                  this.transactionId

                    .toLowerCase()

                );


          }


          // User ID


          if (this.userId) {


            userMatch =


              tx.userId &&


              tx.userId

                .toString()

                .includes(

                  this.userId

                );


          }


          // Status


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


          // Payment Method


          if (this.paymentMethod) {


            paymentMatch =


              tx.paymentMethod ===

              this.paymentMethod;


          }


          // From Date


          if (this.fromDate) {


            fromMatch =


              new Date(

                tx.paymentTime

              ).getTime()


              >=


              new Date(

                this.fromDate

              ).getTime();


          }


          // To Date


          if (this.toDate) {


            const endDate =

              new Date(

                this.toDate

              );


            endDate.setHours(

              23,

              59,

              59,

              999

            );


            toMatch =


              new Date(

                tx.paymentTime

              ).getTime()


              <=


              endDate.getTime();


          }


          return (


            transactionMatch &&


            userMatch &&


            statusMatch &&


            paymentMatch &&


            fromMatch &&


            toMatch


          );


        }

      );


  }


  // ==========================

  // RESET FILTERS

  // ==========================


  resetFilters(): void {


    this.transactionId = '';

    this.userId = '';

    this.status = '';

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

      .then(

        (canvas: any) => {


          const imgData =

            canvas.toDataURL(

              'image/png'

            );


          const pdf =

            new jsPDF();


          const imgWidth =

            190;


          const imgHeight =


            (

              canvas.height *

              imgWidth

            )


            /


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


            this

              .selectedTransaction

              .transactionId


            + '.pdf'


          );


        }

      )

      .catch(

        (error: any) => {


          console.error(

            'PDF Error',

            error

          );


        }

      );


  }


  // ==========================

  // SIDEBAR

  // ==========================


  toggleSidebar(): void {


    this.sidebarOpen =

      !this.sidebarOpen;


  }


  // ==========================

  // NAVIGATION

  // ==========================


  goToDashboard(): void {


    this.router.navigate([

      '/admin-dashboard'

    ]);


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
 