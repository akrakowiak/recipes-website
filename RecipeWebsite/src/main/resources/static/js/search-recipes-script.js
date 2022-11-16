window.addEventListener('load', () => {
    const defaultSelectedRadio = document.querySelector('#radio-button1');
    defaultSelectedRadio.checked = true;

    const labelButtons = document.querySelectorAll('label');
    labelButtons.forEach((button) => {
        button.addEventListener('click', () => {
            let buttonIndex = button.id.replace('label-button', '');
            document.querySelector('#radio-button' + buttonIndex).checked = true;
        });
    });
});