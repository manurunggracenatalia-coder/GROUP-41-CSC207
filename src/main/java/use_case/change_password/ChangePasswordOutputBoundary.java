
package use_case.change_password;

/**
 * Defines the output boundary for the Change Password Use Case.
 */
public interface ChangePasswordOutputBoundary {

    /**
     * Presents a successful password change.
     *
     * @param changePasswordOutputData the successful password change data
     */
    void prepareSuccessView(
            ChangePasswordOutputData changePasswordOutputData);

    /**
     * Presents an error that prevents a password change.
     *
     * @param errorMessage the error message to display
     */
    void prepareFailView(String errorMessage);
}
