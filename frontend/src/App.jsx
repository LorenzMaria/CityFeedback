
import { useEffect, useState } from "react";
import Footer from "./components/Footer";
import Header from "./components/Header";
import Login from "./components/Login";
import BeschwerdeSeite from "./pages/BeschwerdeSeite";
import "./App.css";

function getSystemTheme() {
    return window.matchMedia("(prefers-color-scheme: dark)").matches
        ? "dark"
        : "light";
}

function App() {
    const [currentPage, setCurrentPage] = useState("login");

    const [systemTheme, setSystemTheme] = useState(getSystemTheme);

    const [manualTheme, setManualTheme] = useState(
        () => localStorage.getItem("cityfeedback-theme")
    );

    const theme = manualTheme || systemTheme;

    useEffect(() => {
        const mediaQuery = window.matchMedia("(prefers-color-scheme: dark)");

        function handleThemeChange(event) {
            setSystemTheme(event.matches ? "dark" : "light");
        }

        mediaQuery.addEventListener("change", handleThemeChange);

        return () => {
            mediaQuery.removeEventListener("change", handleThemeChange);
        };
    }, []);

    useEffect(() => {
        document.documentElement.style.colorScheme = theme;
    }, [theme]);

    function toggleTheme() {
        const newTheme = theme === "light" ? "dark" : "light";
        setManualTheme(newTheme);
        localStorage.setItem("cityfeedback-theme", newTheme);
    }

    return (
        <div className="app-shell" data-theme={theme}>
            <div className="theme-switcher">
                <button
                    type="button"
                    className="theme-toggle"
                    onClick={toggleTheme}
                >
                    {theme === "light" ? "🌙 Dark Mode" : "☀️ Light Mode"}
                </button>
            </div>

            <Header />

            {currentPage === "login" ? (
                <Login onLogin={() => setCurrentPage("complaints")} />
            ) : (
                <BeschwerdeSeite onLogout={() => setCurrentPage("login")} />
            )}

            <Footer />
        </div>
    );
}

export default App;
