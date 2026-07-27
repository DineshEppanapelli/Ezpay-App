package com.hcl.ezpay.repository;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


import com.hcl.ezpay.entity.BillEntity;


/**

* ============================================================================

* Bill Repository

* ============================================================================

*

* Repository interface responsible for performing

* database operations related to BillEntity.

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

* for bill-specific business requirements.

*

* ============================================================================

*/

@Repository

public interface BillRepository

        extends JpaRepository<BillEntity, Long> {


    /**

     * =========================================================================

     * Find Bills By User ID

     * =========================================================================

     *

     * Retrieves all bills associated with

     * a specific user.

     *

     * This method is commonly used for:

     * - User Bill Management

     * - Bill Dashboard

     * - Bill Payment Operations

     * - Upcoming Bill Reminders

     *

     * @param userId Unique User Identifier

     * @return List of bills belonging to the user

     */

    List<BillEntity> findByUserId(String userId);


}
 