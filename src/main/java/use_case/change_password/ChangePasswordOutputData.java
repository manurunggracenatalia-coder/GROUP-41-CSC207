
package use_case.change_password;

/**
 * Contains the information returned after a successful password change.
 */
public class ChangePasswordOutputData {

    /**
     * The username of the account whose password was changed.
     */
    private final String username;

    /**
     * Creates output data for a successful password change.
     *
     * @param outputUsername the username of the account
     */
    public ChangePasswordOutputData(final String outputUsername) {
        this.username = outputUsername;
    }

    /**
     * Returns the username of the account.
     *
     * @return the account username
     */
    public String getUsername() {
        return username;
    }
}
