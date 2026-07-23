package com.hcl.ezpay.dto;


public class AdminDashboardDto {


    private Long totalUsers;

    private Long activeUsers;

    private Long blockedUsers;

    private Long totalAccounts;


    public Long getTotalUsers() {

        return totalUsers;

    }


    public void setTotalUsers(Long totalUsers) {

        this.totalUsers = totalUsers;

    }


    public Long getActiveUsers() {

        return activeUsers;

    }


    public void setActiveUsers(Long activeUsers) {

        this.activeUsers = activeUsers;

    }


    public Long getBlockedUsers() {

        return blockedUsers;

    }


    public void setBlockedUsers(Long blockedUsers) {

        this.blockedUsers = blockedUsers;

    }


    public Long getTotalAccounts() {

        return totalAccounts;

    }


    public void setTotalAccounts(Long totalAccounts) {

        this.totalAccounts = totalAccounts;

    }

}
 