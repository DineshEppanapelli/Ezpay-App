package com.hcl.ezpay.repository;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;


import com.hcl.ezpay.entity.UserEntity;


/**

* ============================================================================

* User Repository

* ============================================================================

*

* Repository interface responsible for performing

* database operations related to UserEntity.

*

* By extending JpaRepository, this repository provides:

* - Save Operations

* - Update Operations

* - Delete Operations

* - Find By ID Operations

* - Find All Operations

* - Pagination Support

* - Sorting Support

*

* Additional custom query methods are provided

* to support user registration, authentication,

* verification, and administrative operations.

*

* ============================================================================

*/

public interface UserRepository

        extends JpaRepository<UserEntity, String> {


    /**

     * =========================================================================

     * Generate Next User Sequence Value

     * =========================================================================

     *

     * Retrieves the next value from USER_SEQ.

     *

     * This value is used to generate unique

     * User IDs during registration.

     *

     * Example:

     * USER1001

     * USER1002

     * USER1003

     *

     * @return Next sequence value

     */

    @Query(

            value = "SELECT user_seq.NEXTVAL FROM dual",

            nativeQuery = true)

    Long getNextSequenceValue();


    /**

     * =========================================================================

     * Find User By Email

     * =========================================================================

     *

     * Retrieves user details using

     * the registered email address.

     *

     * Commonly used for:

     * - Login

     * - Registration Verification

     * - OTP Verification

     * - Forgot Password

     * - Profile Management

     *

     * @param userEmail User Email Address

     * @return Optional containing UserEntity

     */

    Optional<UserEntity> findByUserEmail(

            String userEmail);


    /**

     * =========================================================================

     * Check Email Availability

     * =========================================================================

     *

     * Checks whether the provided email

     * already exists in the system.

     *

     * Commonly used during:

     * - User Registration

     * - Account Validation

     *

     * @param userEmail User Email Address

     * @return true if email exists, otherwise false

     */

    boolean existsByUserEmail(

            String userEmail);


    /**

     * =========================================================================

     * Count Users By Active Status

     * =========================================================================

     *

     * Returns the number of users based on

     * account activation status.

     *

     * Commonly used for:

     * - Admin Dashboard Statistics

     * - User Monitoring

     * - Reporting

     *

     * Examples:

     * - Active Users Count

     * - Blocked Users Count

     *

     * @param isActive User Account Status

     * @return Total count of users

     */

    long countByIsActive(

            Boolean isActive);


}
 