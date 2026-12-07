
package use_case.change_password;

import entities.User;

/**
 * Defines the data access operations required for changing a password.
 */
public interface ChangePasswordUserDataAccessInterface {

    /**
     * Updates the password of the supplied user account.
     *
     * @param user the user account with the updated password
     */
    void changePassword(User user);
}
