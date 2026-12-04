import { CATEGORIES } from "./ExpenseForm.jsx";

export default function Filters({ filters, setFilters }) {
  return (
    <div className="card filters">
      <div>
        <label>Category</label>
        <select value={filters.category} onChange={(e) => setFilters({ ...filters, category: e.target.value })}>
          <option value="">All</option>
          {CATEGORIES.map((c) => <option key={c} value={c}>{c}</option>)}
        </select>
      </div>
      <div>
        <label>Month</label>
        <input type="month" value={filters.month} onChange={(e) => setFilters({ ...filters, month: e.target.value })} />
      </div>
      <button className="btn btn-outline" onClick={() => setFilters({ category: "", month: "" })}>Clear</button>
    </div>
  );
}
