package com.hcl.ezpay.dto;


/**

* ============================================================================

* User Header DTO

* ============================================================================

*

* This Data Transfer Object (DTO) is used to transfer

* basic user information required for displaying

* header and profile sections within the EZPAY application.

*

* Header Information Includes:

* - User ID

* - User Name

* - Profile Image

*

* This DTO is primarily used for:

* - User Dashboard Header

* - Navigation Bar Profile Section

* - User Profile Header

*

* ============================================================================

*/

public class UserHeaderDto {


    /**

     * Registered User Name.

     */

    private String userName;


    /**

     * User Profile Image stored

     * as Base64 encoded string.

     */

    private String profileImage;


    /**

     * Unique User Identifier.

     */

    private String userId;


    /**

     * Retrieves User Name.

     *

     * @return User Name

     */

    public String getUserName() {


        return userName;

    }


    /**

     * Sets User Name.

     *

     * @param userName User Name

     */

    public void setUserName(String userName) {


        this.userName = userName;

    }


    /**

     * Retrieves Profile Image.

     *

     * @return Profile Image as Base64 String

     */

    public String getProfileImage() {


        return profileImage;

    }


    /**

     * Sets Profile Image.

     *

     * @param profileImage Profile Image as Base64 String

     */

    public void setProfileImage(String profileImage) {


        this.profileImage = profileImage;

    }


    /**

     * Retrieves User ID.

     *

     * @return User Identifier

     */

    public String getUserId() {


        return userId;

    }


    /**

     * Sets User ID.

     *

     * @param userId User Identifier

     */

    public void setUserId(String userId) {


        this.userId = userId;

    }


}
 