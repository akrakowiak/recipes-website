// fields constraints

const emailRegex = /^(([^<>()[\]\.,;:\s@\"]+(\.[^<>()[\]\.,;:\s@\"]+)*)|(\".+\"))@(([^<>()[\]\.,;:\s@\"]+\.)+[^<>()[\]\.,;:\s@\"]{2,})$/i;

// fields validation messages

const emailIsEmpty = "E-mail must not be empty";
const emailInvalidFormat = "Entered value is not an email";

const passwordIsEmpty = "Password must not be empty";

const confirmPasswordIsEmpty = "Password must not be empty";
const confirmPasswordIsNotEqual = "Entered password does not match with previous";

// handling form fields validation

window.addEventListener('load', () => {

    const form = document.querySelector("form");

    const emailField = form.email;
    const passwordField = form.password;

    const emailValidationMessage = document.querySelector('#email-validation-message');
    const passwordValidationMessage = document.querySelector('#password-validation-message');

    emailField.addEventListener('input', (_) => {
        var email = emailField.value.trim();
        emailValidationMessage.textContent = "";

        if(email.length == 0) {
            emailValidationMessage.textContent = emailIsEmpty;
            return;
        }
        if(!email.toLowerCase().match(emailRegex)) {
            emailValidationMessage.textContent = emailInvalidFormat;
            return;
        }
    });

    passwordField.addEventListener('input', (_) => {
        var password = passwordField.value.trim();
        passwordValidationMessage.textContent = "";

        if(password.length == 0) {
            passwordValidationMessage.textContent = passwordIsEmpty;
            return;
        }
    });

    var confirmPasswordField;
    if((confirmPasswordField = form.confirmPassword) != null) {
        const confirmPasswordValidationMessage = document.querySelector('#confirm-password-validation-message');

        confirmPasswordField.addEventListener('input', (_) => {
            var confirmedPassword = confirmPasswordField.value.trim();
            confirmPasswordValidationMessage.textContent = "";

            if(confirmedPassword.length == 0) {
                confirmPasswordValidationMessage.textContent = confirmPasswordIsEmpty;
                return;
            }

            if(confirmedPassword != passwordField.value) {
                confirmPasswordValidationMessage.textContent = confirmPasswordIsNotEqual;
                return;
            }
        });
    }
});

