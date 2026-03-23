import Dashboard from "./pages/Dashboard";

const params = new URLSearchParams(window.location.search);
const tokenFromUrl = params.get("token");

if (tokenFromUrl) {
  localStorage.setItem("token", tokenFromUrl);

  // limpa URL
  window.history.replaceState({}, document.title, "/");
}

function App() {
  return <Dashboard />;
}

export default App;