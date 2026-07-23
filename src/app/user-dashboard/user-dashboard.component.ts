import { Component, OnInit } from '@angular/core';

import { BankAccountService } from '../bank-account.service';

import { NotificationService } from '../notification.service';

import { UserService } from '../user.service';

import { Router } from '@angular/router';


@Component({

  selector: 'app-user-dashboard',

  templateUrl: './user-dashboard.component.html',

  styleUrls: ['./user-dashboard.component.css']

})

export class UserDashboardComponent implements OnInit {


  userName = '';

  profileImageUrl = 'assets/default-user.png';

  userId!: String;


  balance = 0;

  accountNumber = 0;

  ifscCode='';

  upiId='';


  totalTransactions = 0;

  totalSent = 0;

  totalReceived = 0;


  showBalance = false;


  notifications: any[] = [];

  unreadNotifications: any[] = [];

  showNotificationPopup = false;


  hasAccount = false;

  showCreatePopup = false;


  formData = this.getEmptyForm();


  selectedFile: File | null = null;


  constructor(

    private bankAccountService: BankAccountService,

    private notificationService: NotificationService,

    private userService: UserService,

    private router: Router

  ) {}


  ngOnInit(): void {

    const email = sessionStorage.getItem('email') || '';

    this.loadDashboard(email);

    this.loadUserHeader(email);

  }


  getEmptyForm() {

    return {

      userName: '',

      adharNumber: '',

      panNumber: '',

      upiId: '',

      pin: ''

    };

  }


  loadDashboard(email: string) {

    this.userService.getDashboard(email).subscribe({

      next: (res: any) => {

        if (!res) {

          this.hasAccount = false;

          return;

        }


        this.hasAccount = true;

        this.balance = res.balance || 0;

        this.accountNumber = res.accountNumber || 0;
        sessionStorage.setItem('accountNumber',res.accountNumber);

        this.ifscCode=res.ifscCode ||'';
        sessionStorage.setItem('ifscCode',res.ifscCode);

        this.upiId=res.upiId || '';
        sessionStorage.setItem('upiId',res.upiId);

        this.totalTransactions = res.totalTransactions || 0;

        this.totalSent = res.totalSent || 0;

        this.totalReceived = res.totalReceived || 0;

      },

      error: () => this.hasAccount = false

    });

  }


  loadUserHeader(email: string) {

  this.bankAccountService.getUserHeader(email).subscribe({

    next: (res: any) => {

      if (!res) return;


      this.userName = res.userName || '';

      this.userId = (res.userId) || '';
      sessionStorage.setItem('userId',res.userId);


      if (res.profileImage) {


        this.profileImageUrl =

          'data:image/jpeg;base64,' + res.profileImage;


        /* STORE IMAGE IN SESSION */

        sessionStorage.setItem(

          'profileImage',

          this.profileImageUrl

        );


      }


      if (this.userId) {

        this.loadNotifications();

      }

    }

  });

}
 


  toggleBalance() {

    this.showBalance = !this.showBalance;

  }


  loadNotifications() {

    if (!this.userId) return;


    this.notificationService.getNotifications(this.userId)

      .subscribe({

        next: (res: any[]) => {

          this.notifications = res || [];

          this.unreadNotifications = this.notifications.filter(n => !n.isRead);

        },

        error: () => {

          this.notifications = [];

          this.unreadNotifications = [];

        }

      });

  }


  toggleNotifications() {

    this.showNotificationPopup = !this.showNotificationPopup;

  }


  markAsRead(id: number) {

  this.notificationService.markAsRead(id).subscribe({

    next: () => {


      this.notifications =

        this.notifications.filter(

          n => n.notificationId !== id

        );


      this.unreadNotifications =

        this.unreadNotifications.filter(

          n => n.notificationId !== id

        );


    },

    error: (err) => {

      console.error(err);

    }

  });

}
 


  openCreatePopup() {

    this.showCreatePopup = true;

    this.formData = this.getEmptyForm();

    this.selectedFile = null;

  }


  closePopup() {

    this.showCreatePopup = false;

    this.formData = this.getEmptyForm();

    this.selectedFile = null;

  }


  onFileSelected(event: any) {

    if (event.target.files.length > 0) {

      this.selectedFile = event.target.files[0];

    }

  }


  allowOnlyNumbers(event: KeyboardEvent) {

    const char = event.key;

    if (!/[0-9]/.test(char)) {

      event.preventDefault();

    }

  }


  submitAccount() {


    const email = sessionStorage.getItem('email') || '';


    if (!this.selectedFile) {

      alert('Profile image required');

      return;

    }


    const formDataObj = new FormData();


    formDataObj.append('userName', this.formData.userName);

    formDataObj.append('adharNumber', this.formData.adharNumber);

    formDataObj.append('panNumber', this.formData.panNumber);

    formDataObj.append('upiId', this.formData.upiId);

    formDataObj.append('pin', this.formData.pin);

    formDataObj.append('file', this.selectedFile);


    this.bankAccountService.createAccount(email, formDataObj)

      .subscribe({

        next: (res: any) => {

          alert(res);

          this.closePopup();

          this.loadDashboard(email);

        },

        error: () => alert('Account creation failed')

      });

  }


  onImageError(event: any) {

    event.target.src = 'assets/default-user.png';

  }


  logout() {

    sessionStorage.clear();

    this.router.navigate(['/login']);

  }


}
 