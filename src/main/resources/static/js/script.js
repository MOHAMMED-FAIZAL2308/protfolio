// script.js

// Runs when page loads
document.addEventListener("DOMContentLoaded", function () {
    console.log("✅ Portfolio page loaded");

    // Smooth scroll for navigation links
    const navLinks = document.querySelectorAll("nav a");
    navLinks.forEach(link => {
        link.addEventListener("click", function (e) {
            if (this.hash !== "") {
                e.preventDefault();
                const target = document.querySelector(this.hash);
                if (target) {
                    target.scrollIntoView({ behavior: "smooth" });
                }
            }
        });
    });
});
