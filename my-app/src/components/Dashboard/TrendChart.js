export default function TrendChart({ trends }) {
  const maxValue = Math.max(...trends.map((item) => item.value));

  return (
    <div className="trend-card">
      <div className="trend-header">
        <div>
          <p>Rent collection trend</p>
          <h3>Monthly performance</h3>
        </div>
        <div className="trend-pill">Updated</div>
      </div>
      <div className="trend-graph">
        {trends.map((item) => (
          <div className="trend-bar" key={item.label}>
            <span className="bar-label">{item.label}</span>
            <div className="bar-track">
              <div className="bar-filled" style={{ height: `${(item.value / maxValue) * 100}%` }} />
            </div>
            <span className="bar-value">${item.value}k</span>
          </div>
        ))}
      </div>
      <div className="trend-summary">
        <div>
          <p>Growth</p>
          <strong>+14.8%</strong>
        </div>
        <div>
          <p>On-time</p>
          <strong>92%</strong>
        </div>
      </div>
    </div>
  );
}
