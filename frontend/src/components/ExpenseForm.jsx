import { useState, useEffect } from "react";

export const CATEGORIES = ["FOOD", "TRAVEL", "SHOPPING", "BILLS", "HEALTH", "OTHER"];

const today = () => new Date().toISOString().split("T")[0];
const emptyForm = { title: "", amount: "", category: "FOOD", expenseDate: today(), description: "" };

// Used for BOTH adding and editing. If "editingExpense" is given, the form is in edit mode.
export default function ExpenseForm({ onSubmit, editingExpense, onCancel }) {
  const [form, setForm] = useState(emptyForm);

  // When the user clicks "Edit", fill the form with that expense
  useEffect(() => {
    if (editingExpense) {
      setForm({
        title: editingExpense.title,
        amount: editingExpense.amount,
        category: editingExpense.category,
        expenseDate: editingExpense.expenseDate,
        description: editingExpense.description || "",
      });
    } else {
      setForm(emptyForm);
    }
  }, [editingExpense]);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const ok = await onSubmit({ ...form, amount: Number(form.amount) });
    if (ok) setForm({ ...emptyForm, expenseDate: today() });
  };

  return (
    <form className="card" onSubmit={handleSubmit}>
      <h3>{editingExpense ? "Edit Expense" : "Add Expense"}</h3>
      <div className="form-grid">
        <div>
          <label>Title</label>
          <input name="title" value={form.title} onChange={handleChange} required />
        </div>
        <div>
          <label>Amount (₹)</label>
          <input type="number" step="0.01" min="0.01" name="amount" value={form.amount} onChange={handleChange} required />
        </div>
        <div>
          <label>Category</label>
          <select name="category" value={form.category} onChange={handleChange}>
            {CATEGORIES.map((c) => <option key={c} value={c}>{c}</option>)}
          </select>
        </div>
        <div>
          <label>Date</label>
          <input type="date" name="expenseDate" value={form.expenseDate} onChange={handleChange} required />
        </div>
      </div>
      <label>Description (optional)</label>
      <input name="description" value={form.description} onChange={handleChange} />
      <div className="btn-row">
        <button className="btn" type="submit">{editingExpense ? "Update" : "Add Expense"}</button>
        {editingExpense && <button type="button" className="btn btn-outline" onClick={onCancel}>Cancel</button>}
      </div>
    </form>
  );
}
