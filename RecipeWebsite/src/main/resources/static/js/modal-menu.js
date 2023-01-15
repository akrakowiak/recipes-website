const hideModalMenu = (menuIndex) => {
    document.querySelector("#dropdown").style.display = "none";
    document.querySelectorAll(".modal-menu")[menuIndex].style.display = "none";
};

const displayModalMenu = (menuIndex) => {
    document.querySelector("#dropdown").style.display = "flex";
    console.log(menuIndex);
    document.querySelectorAll(".modal-menu")[menuIndex].style.display = "flex";
};

window.addEventListener("load", () => {
    const exitIcons = document.querySelectorAll(".modal-navbar img");
    const deleteButtons = document.querySelectorAll(".delete-recipe-button")

    exitIcons.forEach((exitIcon, index) => {
        exitIcon.addEventListener("click", event => hideModalMenu(index));
    });

    deleteButtons.forEach((deleteButton, index) => {
        deleteButton.addEventListener("click", event => displayModalMenu(index));
    });
});