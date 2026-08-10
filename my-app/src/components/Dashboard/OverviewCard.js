export default function OverviewCard({ title, value, label, accent }) {
  return (
    <div className={`overview-card ${accent}`}>
      <div>
        <p>{title}</p>
        <h3>{value}</h3>
      </div>
      <span>{label}</span>
    </div>
  );
}
