const filledStarUrl = "http://localhost:5000/resources/assets/images/star-filled-icon.png";
const outlineStarUrl = "http://localhost:5000/resources/assets/images/star-outline-icon.png";

window.addEventListener("load", () => {
    const stars = document.querySelectorAll(".star");
    const starsPanel = document.querySelector("#stars");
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
