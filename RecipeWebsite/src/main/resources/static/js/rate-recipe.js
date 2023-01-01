const filledStarUrl = "http://localhost:5000/resources/assets/images/star-filled-64px.png";
const outlineStarUrl = "http://localhost:5000/resources/assets/images/star-outline-64px.png";

window.addEventListener("load", () => {
    const stars = document.querySelectorAll(".star");
    const starsPanel = document.querySelector("#stars");
    const radioButtons = document.querySelectorAll("input[type=radio]");
    var currentSelectedStarIndex = null;

    stars.forEach((star, index) => {
        star.addEventListener("mouseover", () => {
            for(i=0; i<stars.length; i++) {
                if(i <= index) {
                    stars[i].src = filledStarUrl;
                } else {
                    stars[i].src = outlineStarUrl;
                }
            }
        });
        star.addEventListener("click", () => {
            currentSelectedStarIndex = index;
            radioButtons[index].checked = true;
        });
    });

    starsPanel.addEventListener("mouseleave", () => {
        if(currentSelectedStarIndex == null) {
            stars.forEach(star => {
                star.src = outlineStarUrl;
            });
        } else {
            for(i=0; i<stars.length; i++) {
                if(i <= currentSelectedStarIndex) {
                    stars[i].src = filledStarUrl;
                } else {
                    stars[i].src = outlineStarUrl;
                }
            }
        }
    });
});

const removeStarsSelection = (elements, lastIndex) => {
    for(i=0; i<=lastIndex; i++) {
        elements[i].src = outlineStarUrl;
    }
}
