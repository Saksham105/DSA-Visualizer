
export default function ArrayIllustration() {
  const values = [12, 25, 8, 40]

  return (
    <svg
      viewBox="0 0 280 105"
      className="w-full h-20"
      xmlns="http://www.w3.org/2000/svg"
      role="img"
      aria-label="Array containing four indexed elements"
    >
      {values.map((value, index) => (
        <g key={index}>
          {/* Index */}
          <text
            x={38 + index * 68}
            y="34"
            textAnchor="middle"
            fill="#94a3b8"
            fontSize="10"
            fontFamily="monospace"
          >
            {index}
          </text>

          {/* Array cell */}
          <rect
            x={10 + index * 68}
            y="42"
            width="56"
            height="38"
            rx="5"
            fill="#1e293b"
            stroke="#34d399"
            strokeWidth="1.5"
          />

          {/* Element value */}
          <text
            x={38 + index * 68}
            y="66"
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
    </svg>
  )
}
