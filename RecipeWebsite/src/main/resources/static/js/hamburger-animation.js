window.addEventListener("load", () => {
    const hamburgerIcon = document.querySelectorAll(".hamburger")[0];
    const dropdownMenu = document.querySelector("#dropdown-menu");
    const activeHamburgerClass = "is-active";

        hamburgerIcon.addEventListener("click", () => {
            hamburgerIcon.classList.add(activeHamburgerClass);
            dropdownMenu.style.display = "flex";
        });

        dropdownMenu.addEventListener("click", () => {
            hamburgerIcon.classList.remove(activeHamburgerClass);
            dropdownMenu.style.display = "none";
        })
});