
package use_case.change_password;

import entities.User;
import entities.UserFactory;

/**
 * Implements the Change Password Use Case by validating and updating
 * the user's password.
 */
public class ChangePasswordInteractor
        implements ChangePasswordInputBoundary {

    /**
     * The data access interface for updating user passwords.
     */
    private final ChangePasswordUserDataAccessInterface userDataAccessObject;

    /**
     * The output boundary for reporting password change results.
     */
    private final ChangePasswordOutputBoundary userPresenter;

    /**
     * The factory used to create user entities.
     */
    private final UserFactory userFactory;

    /**
     * Creates the change password interactor with its dependencies.
     *
     * @param userDataAccessInterface the user data access interface
     * @param changePasswordOutputBoundary the output boundary
     * @param factory the factory used to create users
     */
    public ChangePasswordInteractor(
            final ChangePasswordUserDataAccessInterface userDataAccessInterface,
            final ChangePasswordOutputBoundary changePasswordOutputBoundary,
            final UserFactory factory) {
        this.userDataAccessObject = userDataAccessInterface;
        this.userPresenter = changePasswordOutputBoundary;
        this.userFactory = factory;
    }

    /**
     * Validates the new password and updates the user account.
     * Reports an error if the password is empty.
     *
     * @param changePasswordInputData the submitted password change data
     */
    @Override
    public void execute(
            final ChangePasswordInputData changePasswordInputData) {
        if ("".equals(changePasswordInputData.getPassword())) {
            userPresenter.prepareFailView("Password can't be empty");
        } else {
            final User user = userFactory.create(
                    changePasswordInputData.getUsername(),
                    changePasswordInputData.getPassword());

            userDataAccessObject.changePassword(user);

            final ChangePasswordOutputData changePasswordOutputData =
                    new ChangePasswordOutputData(user.getName());
            userPresenter.prepareSuccessView(changePasswordOutputData);
        }
    }
}
