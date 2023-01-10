window.addEventListener("load", () => {
    const submitButtons = document.querySelectorAll(".bookmark-submit-button");
    const bookmarkIcons = document.querySelectorAll(".bookmark-icon");

    bookmarkIcons.forEach((bookmarkIcon, index) => {
        bookmarkIcon.addEventListener("click", () => {
            submitButtons[index].click();
        });
    });
});