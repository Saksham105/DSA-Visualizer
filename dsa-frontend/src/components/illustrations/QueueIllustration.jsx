
export default function QueueIllustration() {
  const values = [12, 25, 8, 40]

  return (
    <svg
      viewBox="0 0 280 105"
      className="w-full h-20"
      xmlns="http://www.w3.org/2000/svg"
      role="img"
      aria-label="Queue illustration"
    >
      {values.map((value, index) => (
        <g key={index}>
          {/* Queue element */}
          <rect
            x={10 + index * 68}
            y="35"
            width="54"
            height="38"
            rx="5"
            fill="#1e293b"
            stroke="#34d399"
            strokeWidth="1.5"
          />

          {/* Value */}
          <text
            x={37 + index * 68}
            y="58"
            textAnchor="middle"
            fill="#e2e8f0"
            fontSize="20"
            fontWeight="bold"
            fontFamily="monospace"
          >
            {value}
          </text>
        </g>
      ))}

      {/* Front */}
      <text
        x="37"
        y="25"
        textAnchor="middle"
        fill="#34d399"
        fontSize="20"
        fontFamily="monospace"
      >
        FRONT
      </text>

      {/* Rear */}
      <text
        x="241"
        y="25"
        textAnchor="middle"
        fill="#34d399"
        fontSize="20"
        fontFamily="monospace"
      >
        REAR
      </text>
    </svg>
  )
}
