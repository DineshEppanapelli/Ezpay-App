import { Component, OnInit } from '@angular/core';

import { Router } from '@angular/router';

import { AdminService } from '../admin.service';


@Component({

  selector: 'app-admin-dashboard',

  templateUrl: './admin-dashboard.component.html',

  styleUrls: ['./admin-dashboard.component.css']

})

export class AdminDashboardComponent implements OnInit {


  sidebarOpen = false;


  users: any[] = [];


  totalUsers = 0;

  activeUsers = 0;

  blockedUsers = 0;

  totalAccounts = 0;


  selectedUserId = '';

  showAddMoneyPopup = false;

  amount = 0;


  constructor(

    private router: Router,

    private adminService: AdminService

  ) { }


  ngOnInit(): void {

    this.loadUsers();

  }


  toggleSidebar(): void {

    this.sidebarOpen = !this.sidebarOpen;

  }


  loadUsers(): void {


  this.adminService

    .getAllUsers()

    .subscribe({


      next: (data: any) => {


        this.users = data;


      },


      error: (error: any) => {


        console.error(

          'Error loading users',

          error

        );


      }


    });


  this.adminService

    .getDashboardCounts()

    .subscribe({


      next: (dashboard: any) => {


        this.totalUsers =

          dashboard.totalUsers;


        this.activeUsers =

          dashboard.activeUsers;


        this.blockedUsers =

          dashboard.blockedUsers;


        this.totalAccounts =

          dashboard.totalAccounts;


      },


      error: (error: any) => {


        console.error(

          'Error loading dashboard',

          error

        );


      }


    });


}
 


  activateUser(userId: string): void {


    this.adminService

      .activateUser(userId)

      .subscribe({


        next: () => {


          alert('User Activated Successfully');


          this.loadUsers();


        },


        error: (error: any) => {


          console.error(error);


        }


      });


  }


  blockUser(userId: string): void {


    this.adminService

      .blockUser(userId)

      .subscribe({


        next: () => {


          alert('User Blocked Successfully');


          this.loadUsers();


        },


        error: (error: any) => {


          console.error(error);


        }


      });


  }


  openAddMoneyPopup(user: any): void {


    this.selectedUserId = user.userId;


    this.amount = 0;


    this.showAddMoneyPopup = true;


  }


  closePopup(): void {


    this.showAddMoneyPopup = false;


    this.selectedUserId = '';


    this.amount = 0;


  }


  addAmount(): void {


    if (!this.amount || this.amount <= 0) {


      alert(

        'Please enter a valid amount'

      );


      return;


    }


    this.adminService

      .addAmount(

        this.selectedUserId,

        this.amount

      )

      .subscribe({


        next: (response: any) => {


          alert(response);


          this.closePopup();


          this.loadUsers();


        },


        error: (error: any) => {


          console.error(error);


          alert(

            'Unable to add amount'

          );


        }


      });


  }


  goToDashboard(): void {


    this.router.navigate([

      '/admin-dashboard'

    ]);


  }


  goToTransactions(): void {


    this.router.navigate([

      '/admin-transactions'

    ]);


  }


  logout(): void {


    sessionStorage.clear();


    this.router.navigate([

      '/login'

    ]);


  }


}
 