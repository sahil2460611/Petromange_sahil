
import { TrendingUp, TrendingDown } from 'lucide-react';

const colorClasses = {
  blue: 'bg-blue-50 text-blue-600',
  green: 'bg-green-50 text-green-600',
  orange: 'bg-orange-50 text-orange-600',
  red: 'bg-red-50 text-red-600',
};

export default function MetricsCard({
  title,
  value,
  change,
  icon,
  color,
  isNegativeGood = false,
}) {
  const isPositive = isNegativeGood ? change < 0 : change > 0;
  const changeAbs = Math.abs(change);

  return (
    <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-6 hover:shadow-md transition-shadow">
      {/* Title on top */}
      <h3 className="text-slate-600 text-sm font-medium mb-2">{title}</h3>

      {/* Icon under the title */}
      <div className={`inline-flex items-center justify-center p-3 rounded-lg ${colorClasses[color]} mb-3`}>
        {icon}
      </div>

      {/* Main value */}
      <p className="text-3xl font-bold text-slate-900 mb-2">{value}</p>

      {/* Change indicator at the bottom (optional) */}
      {change !== 0 && (
        <div
          className={`flex items-center space-x-1 text-sm font-medium ${
            isPositive ? 'text-green-600' : 'text-red-600'
          }`}
        >
          {isPositive ? (
            <TrendingUp className="w-4 h-4" />
          ) : (
            <TrendingDown className="w-4 h-4" />
          )}
          <span>{changeAbs}%</span>
        </div>
      )}
    </div>
  );
}
``
