
export default function LinkedListIllustration() {
  const values = [12, 25, 8, 40]

  return (
    <svg
      viewBox="0 0 280 105"
      className="w-full h-20"
      xmlns="http://www.w3.org/2000/svg"
      role="img"
      aria-label="Linked list illustration"
    >
      {values.map((value, index) => (
        <g key={index}>
          {/* Connection */}
          {index < values.length - 1 && (
            <>
              <line
                x1={64 + index * 70}
                y1="55"
                x2={77 + index * 70}
                y2="55"
                stroke="#34d399"
                strokeWidth="1.5"
              />
              <path
                d={`M ${73 + index * 70} 51 L ${78 + index * 70} 55 L ${73 + index * 70} 59`}
                fill="none"
                stroke="#34d399"
                strokeWidth="1.5"
              />
            </>
          )}

          {/* Node */}
          <rect
            x={10 + index * 70}
            y="36"
            width="54"
            height="38"
            rx="5"
            fill="#1e293b"
            stroke="#34d399"
            strokeWidth="1.5"
          />

          {/* Value */}
          <text
            x={37 + index * 70}
            y="59"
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
