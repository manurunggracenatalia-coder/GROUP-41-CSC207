
package use_case.change_password;

/**
 * Contains the information submitted for a password change request.
 */
public class ChangePasswordInputData {

    /**
     * The username of the account.
     */
    private final String username;

    /**
     * The new password for the account.
     */
    private final String password;

    /**
     * Creates input data for a password change request.
     *
     * @param inputUsername the username of the account
     * @param inputPassword the new password
     */
    public ChangePasswordInputData(final String inputUsername,
                                   final String inputPassword) {
        this.username = inputUsername;
        this.password = inputPassword;
    }

    /**
     * Returns the username of the account.
     *
     * @return the account username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the new password.
     *
     * @return the new password
     */
    public String getPassword() {
        return password;
    }
}
