window.addEventListener("load", () => {

  const selectedButtonClass = "selected-navbar-button";
  const allButtonsClass = "navbar-button";

  const allButtons = document.querySelectorAll("." + allButtonsClass);
  allButtons.forEach(button => {
    button.addEventListener("click", (_) => {
        let currentSelectedButton = document.querySelectorAll("." + selectedButtonClass)[0];
        currentSelectedButton.classList.remove(selectedButtonClass);
        button.classList.add(selectedButtonClass);

        let buttonId = button.id;

        document.querySelector("#recipe-information").style.display = "none";
        document.querySelector("#ingredients").style.display = "none";
        document.querySelector("#how-to-prepare").style.display = "none";

        if(buttonId == "btn-1") {
            document.querySelector("#recipe-information").style.display = "block";
            return;
        }

        if(buttonId == "btn-2") {
            document.querySelector("#ingredients").style.display = "flex";
            return;
        }

        if(buttonId == "btn-3") {
            document.querySelector("#how-to-prepare").style.display = "block";
            return;
        }
    });
  });

});
