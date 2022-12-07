window.addEventListener("load", () => {
  var ingredientsCount = 0;
  const addIngredientButton = document.querySelector("#add-ingredient");
  const removeIngredientButton = document.querySelector("#remove-ingredient");
  const ingredientsPanels = document.querySelectorAll(".ingredient-fields");

  ingredientsPanels.forEach((panel) => {
    panel.style.display = "none";
  });
  ingredientsPanels[ingredientsCount].style.display = "flex";

  addIngredientButton.addEventListener("click", () => {
    ingredientsCount++;
    if (ingredientsCount > 0) {
      removeIngredientButton.style.display = "flex";
    } else {
      removeIngredientButton.style.display = "none";
    }
    ingredientsPanels[ingredientsCount].style.display = "flex";
  });

  removeIngredientButton.addEventListener("click", () => {
    if (ingredientsCount > 0) {
      ingredientsPanels[ingredientsCount].childNodes.forEach((child) => {
        if (typeof child.nodeName == "undefined" || child.nodeName != "INPUT") {
          return;
        }
        console.log(child.value);
        child.value = "";
      });
      ingredientsPanels[ingredientsCount].style.display = "none";
      ingredientsCount--;
      if (ingredientsCount == 0) {
        removeIngredientButton.style.display = "none";
      }
    }
  });

  const addImageButton = document.querySelector("#add-recipe-image");
  const imageInput = document.querySelector("input[type=file]");
  addImageButton.addEventListener("click", () => {
    imageInput.click();
  });

  imageInput.addEventListener("input", () => {
    let selectedFile = imageInput.value;
    addImageButton.innerText =
      selectedFile != "" ? selectedFile : "Choose an image";
  });
});
