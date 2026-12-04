import { useEffect, useState } from "react";
import api, { getErrorMessage } from "../api/axios.js";
import CategoryChart from "../components/CategoryChart.jsx";

export default function Dashboard() {
  const [data, setData] = useState(null);
  const [error, setError] = useState("");

  // Runs once when the page opens
  useEffect(() => {
    api.get("/dashboard")
      .then((res) => setData(res.data))
      .catch((err) => setError(getErrorMessage(err)));
  }, []);

  if (error) return <p className="error">{error}</p>;
  if (!data) return <p>Loading...</p>;

  return (
    <div>
      <h2>Dashboard</h2>

      <div className="stats">
        <div className="card stat">
          <p>Total Expenses</p>
          <h3>₹{Number(data.totalExpenses).toFixed(2)}</h3>
        </div>
        <div className="card stat">
          <p>This Month</p>
          <h3>₹{Number(data.currentMonthExpenses).toFixed(2)}</h3>
        </div>
      </div>

      <div className="grid-2">
        <div className="card">
          <h3>Spending by Category</h3>
          <CategoryChart categoryTotals={data.categoryTotals} />
        </div>

        <div className="card">
          <h3>Recent Transactions</h3>
          {data.recentTransactions.length === 0 && <p className="hint">No expenses yet.</p>}
          {data.recentTransactions.map((e) => (
            <div className="recent-item" key={e.id}>
              <div>
                <strong>{e.title}</strong>
                <div className="hint">{e.category} • {e.expenseDate}</div>
              </div>
              <strong>₹{Number(e.amount).toFixed(2)}</strong>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
