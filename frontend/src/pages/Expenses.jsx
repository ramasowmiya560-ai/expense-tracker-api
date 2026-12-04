import { useEffect, useState } from "react";
import api, { getErrorMessage } from "../api/axios.js";
import ExpenseForm from "../components/ExpenseForm.jsx";
import ExpenseList from "../components/ExpenseList.jsx";
import Filters from "../components/Filters.jsx";

export default function Expenses() {
  const [expenses, setExpenses] = useState([]);
  const [filters, setFilters] = useState({ category: "", month: "" });
  const [editingExpense, setEditingExpense] = useState(null);
  const [error, setError] = useState("");

  // Load expenses (with filters) from the backend
  const loadExpenses = async () => {
    try {
      const params = {};
      if (filters.category) params.category = filters.category;
      if (filters.month) params.month = filters.month;
      const res = await api.get("/expenses", { params });
      setExpenses(res.data);
    } catch (err) {
      setError(getErrorMessage(err));
    }
  };

  // Reload whenever the filters change
  useEffect(() => {
    loadExpenses();
  }, [filters]);

  // Add OR update, depending on edit mode. Returns true when it worked.
  const saveExpense = async (data) => {
    setError("");
    try {
      if (editingExpense) {
        await api.put(`/expenses/${editingExpense.id}`, data);
        setEditingExpense(null);
      } else {
        await api.post("/expenses", data);
      }
      loadExpenses();
      return true;
    } catch (err) {
      setError(getErrorMessage(err));
      return false;
    }
  };

  const deleteExpense = async (id) => {
    if (!window.confirm("Delete this expense?")) return;
    try {
      await api.delete(`/expenses/${id}`);
      loadExpenses();
    } catch (err) {
      setError(getErrorMessage(err));
    }
  };

  return (
    <div>
      <h2>My Expenses</h2>
      {error && <p className="error">{error}</p>}
      <ExpenseForm onSubmit={saveExpense} editingExpense={editingExpense} onCancel={() => setEditingExpense(null)} />
      <Filters filters={filters} setFilters={setFilters} />
      <ExpenseList
        expenses={expenses}
        onEdit={(e) => { setEditingExpense(e); window.scrollTo({ top: 0, behavior: "smooth" }); }}
        onDelete={deleteExpense}
      />
    </div>
  );
}
