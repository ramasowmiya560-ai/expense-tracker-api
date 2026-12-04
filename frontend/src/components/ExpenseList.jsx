export default function ExpenseList({ expenses, onEdit, onDelete }) {
  if (expenses.length === 0) {
    return <div className="card"><p className="hint">No expenses found.</p></div>;
  }

  return (
    <div className="card table-wrap">
      <table>
        <thead>
          <tr>
            <th>Date</th><th>Title</th><th>Category</th><th>Amount</th><th>Description</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {expenses.map((e) => (
            <tr key={e.id}>
              <td>{e.expenseDate}</td>
              <td>{e.title}</td>
              <td><span className={`tag cat-${e.category}`}>{e.category}</span></td>
              <td>₹{Number(e.amount).toFixed(2)}</td>
              <td>{e.description}</td>
              <td>
                <button className="btn btn-small" onClick={() => onEdit(e)}>Edit</button>{" "}
                <button className="btn btn-small btn-danger" onClick={() => onDelete(e.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
