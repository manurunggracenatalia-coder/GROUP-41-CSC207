
package use_case.change_password;

/**
 * Defines the input boundary for the Change Password Use Case.
 */
public interface ChangePasswordInputBoundary {

    /**
     * Processes a password change request.
     *
     * @param changePasswordInputData the submitted password change data
     */
    void execute(ChangePasswordInputData changePasswordInputData);
}
