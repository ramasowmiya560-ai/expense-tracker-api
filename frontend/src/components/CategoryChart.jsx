// A simple bar chart made with plain HTML/CSS (no chart library needed)
export default function CategoryChart({ categoryTotals }) {
  const entries = Object.entries(categoryTotals || {});
  const max = Math.max(...entries.map(([, v]) => Number(v)), 1);

  return (
    <div>
      {entries.map(([category, amount]) => (
        <div className="bar-row" key={category}>
          <span className="bar-label">{category}</span>
          <div className="bar-track">
            <div className={`bar-fill cat-${category}`} style={{ width: `${(Number(amount) / max) * 100}%` }} />
          </div>
          <span className="bar-value">₹{Number(amount).toFixed(2)}</span>
        </div>
      ))}
    </div>
  );
}
